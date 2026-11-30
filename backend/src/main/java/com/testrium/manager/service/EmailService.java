// Copyright 2025-2026 Mohammad Saddam Hossain and the Testrium contributors
// SPDX-License-Identifier: Apache-2.0

package com.testrium.manager.service;

import com.testrium.manager.entity.ProjectEmailConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Properties;

/**
 * Sends Testrium's email.
 *
 * <p>Which SMTP server is used:
 * <ul>
 *   <li><b>Global email</b> (e.g. verification): the SMTP saved on the admin Settings page,
 *       then the {@code MAIL_SMTP_*} environment variables, then the first project
 *       that has its own SMTP configured.</li>
 *   <li><b>Project email</b> (test run assigned/completed): the project's own SMTP,
 *       then the admin Settings SMTP, then the {@code MAIL_SMTP_*} environment variables.</li>
 * </ul>
 * If no source is configured, the email is skipped.
 */
@Service
public class EmailService {

    /** Resolved SMTP connection details, independent of where they were configured. */
    record SmtpSettings(String source, String host, int port, String username,
                        String password, String from, boolean tls) {}

    private final ProjectEmailConfigService projectEmailConfigService;
    private final SettingsService settingsService;

    private final String envHost;
    private final String envPort;
    private final String envUsername;
    private final String envPassword;
    private final String envFrom;
    private final String envStartTls;
    private final String appBaseUrl;
    private final String appPublicPort;

    public EmailService(ProjectEmailConfigService projectEmailConfigService,
                        SettingsService settingsService,
                        @Value("${mail.smtp.host:}") String envHost,
                        @Value("${mail.smtp.port:587}") String envPort,
                        @Value("${mail.smtp.username:}") String envUsername,
                        @Value("${mail.smtp.password:}") String envPassword,
                        @Value("${mail.smtp.from:}") String envFrom,
                        @Value("${mail.smtp.starttls.enable:true}") String envStartTls,
                        @Value("${app.base-url:}") String appBaseUrl,
                        @Value("${app.public-port:}") String appPublicPort) {
        this.projectEmailConfigService = projectEmailConfigService;
        this.settingsService = settingsService;
        this.envHost = envHost;
        this.envPort = envPort;
        this.envUsername = envUsername;
        this.envPassword = envPassword;
        this.envFrom = envFrom;
        this.envStartTls = envStartTls;
        this.appBaseUrl = appBaseUrl;
        this.appPublicPort = appPublicPort;
    }

    // ── SMTP selection ────────────────────────────────────────────────────────

    /** SMTP for email that does not belong to a project. */
    Optional<SmtpSettings> resolveGlobalSmtp() {
        return fromAdminSettings()
                .or(this::fromEnvironment)
                .or(() -> projectEmailConfigService.findFirstConfigured().flatMap(this::fromProject));
    }

    /** SMTP for a project's email: the project's own, falling back to the global SMTP. */
    Optional<SmtpSettings> resolveProjectSmtp(Long projectId) {
        Optional<SmtpSettings> project = projectId == null ? Optional.empty()
                : projectEmailConfigService.getConfigEntity(projectId).flatMap(this::fromProject);
        return project
                .or(this::fromAdminSettings)
                .or(this::fromEnvironment);
    }

    private Optional<SmtpSettings> fromAdminSettings() {
        String host = settingsService.getSmtpHost();
        String username = settingsService.getSmtpUsername();
        String password = settingsService.getSmtpPassword();
        if (isBlank(host) || isBlank(username) || isBlank(password)) return Optional.empty();
        return Optional.of(new SmtpSettings("admin settings", host, settingsService.getSmtpPort(),
                username, password, orDefault(settingsService.getSmtpFrom(), username),
                settingsService.isSmtpTls()));
    }

    private Optional<SmtpSettings> fromEnvironment() {
        if (isBlank(envHost) || isBlank(envUsername) || isBlank(envPassword)) return Optional.empty();
        return Optional.of(new SmtpSettings("environment", envHost, parsePort(envPort),
                envUsername, envPassword, orDefault(envFrom, envUsername),
                !"false".equalsIgnoreCase(envStartTls)));
    }

    private Optional<SmtpSettings> fromProject(ProjectEmailConfig config) {
        if (!Boolean.TRUE.equals(config.getEnabled())
                || isBlank(config.getSmtpHost())
                || isBlank(config.getSmtpUsername())
                || isBlank(config.getSmtpPassword())) {
            return Optional.empty();
        }
        String password = projectEmailConfigService.decryptPassword(config.getSmtpPassword());
        if (isBlank(password)) return Optional.empty();
        return Optional.of(new SmtpSettings("project " + config.getProjectId(), config.getSmtpHost(),
                parsePort(config.getSmtpPort()), config.getSmtpUsername(), password,
                orDefault(config.getFromAddress(), config.getSmtpUsername()),
                "true".equalsIgnoreCase(config.getTls())));
    }

    // ── Sending ───────────────────────────────────────────────────────────────

    JavaMailSender buildSender(SmtpSettings smtp) {
        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        sender.setHost(smtp.host());
        sender.setPort(smtp.port());
        sender.setUsername(smtp.username());
        sender.setPassword(smtp.password());

        Properties props = sender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", smtp.tls() ? "true" : "false");
        return sender;
    }

    private void send(SmtpSettings smtp, String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(smtp.from());
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        buildSender(smtp).send(message);
    }

    @Async
    public void sendAsync(Long projectId, String to, String subject, String body) {
        Optional<SmtpSettings> smtp = resolveProjectSmtp(projectId);
        if (smtp.isEmpty()) return;
        try {
            send(smtp.get(), to, subject, body);
        } catch (Exception e) {
            System.err.println("[EmailService] Failed to send to " + to
                    + " via " + smtp.get().source() + ": " + e.getMessage());
        }
    }

    public void sendTestRunAssigned(String toEmail, String assigneeName, String runName,
                                    String projectName, Long runId, Long projectId) {
        String body = "Hi " + assigneeName + ",\n\n" +
                "A test run has been assigned to you:\n\n" +
                "  Run:     " + runName + "\n" +
                "  Project: " + projectName + "\n\n" +
                "Log in to Testrium to start executing tests.\n\nBest regards,\nTestrium";
        sendAsync(projectId, toEmail, "[Testrium] Test Run Assigned: " + runName, body);
    }

    public void sendTestRunCompleted(String toEmail, String recipientName, String runName,
                                     String projectName, int passed, int failed, int total, Long projectId) {
        String body = "Hi " + recipientName + ",\n\n" +
                "A test run has been completed:\n\n" +
                "  Run:     " + runName + "\n" +
                "  Project: " + projectName + "\n\n" +
                "Results:\n" +
                "  Passed:  " + passed + " / " + total + "\n" +
                "  Failed:  " + failed + " / " + total + "\n\n" +
                "Log in to Testrium to view the full report.\n\nBest regards,\nTestrium";
        sendAsync(projectId, toEmail, "[Testrium] Test Run Completed: " + runName, body);
    }

    /**
     * Sends a verification email using the global SMTP (see class docs).
     * Silently skips if no SMTP is configured anywhere.
     */
    public void sendVerificationEmail(String toEmail, String token) {
        Optional<SmtpSettings> smtp = resolveGlobalSmtp();
        if (smtp.isEmpty()) {
            System.err.println("[EmailService] No SMTP configured; verification email to "
                    + toEmail + " was not sent");
            return;
        }
        try {
            String body = "Hello,\n\nPlease verify your email:\n\n" + verificationLink(token) +
                    "\n\nThis link expires in 5 minutes.\n\nBest regards,\nTestrium";
            send(smtp.get(), toEmail, "Verify Your Email - Testrium", body);
        } catch (Exception e) {
            System.err.println("[EmailService] Failed to send verification to " + toEmail
                    + " via " + smtp.get().source() + ": " + e.getMessage());
        }
    }

    String verificationLink(String token) {
        return baseUrl() + "/verify-email?token=" + token;
    }

    /** APP_BASE_URL, else http://localhost:APP_PORT (Docker), else the Vite dev server. */
    String baseUrl() {
        String base;
        if (!isBlank(appBaseUrl)) {
            base = appBaseUrl.trim();
        } else if (!isBlank(appPublicPort)) {
            String port = appPublicPort.trim();
            base = "80".equals(port) ? "http://localhost" : "http://localhost:" + port;
        } else {
            base = "http://localhost:5173";
        }
        while (base.endsWith("/")) base = base.substring(0, base.length() - 1);
        return base;
    }

    /** Sends a test email using only the project's own SMTP, so admins can check that config. */
    public void sendTestEmailForProject(Long projectId, String toEmail) {
        SmtpSettings smtp = projectEmailConfigService.getConfigEntity(projectId)
                .flatMap(this::fromProject)
                .orElseThrow(() -> new RuntimeException("Email is not configured for this project"));
        try {
            send(smtp, toEmail, "[Testrium] Test Email",
                    "Hi,\n\nThis is a test email from Testrium.\n\n" +
                    "Your email notifications are configured correctly.\n\nBest regards,\nTestrium");
        } catch (Exception e) {
            throw new RuntimeException("Failed to send test email: " + e.getMessage(), e);
        }
    }

    /** Sends a test email using only the SMTP saved on the admin Settings page. */
    public void sendTestEmailGlobal(String toEmail) {
        SmtpSettings smtp = fromAdminSettings()
                .orElseThrow(() -> new RuntimeException(
                        "Save an SMTP host, username and password before sending a test email"));
        try {
            send(smtp, toEmail, "[Testrium] Test Email",
                    "Hi,\n\nThis is a test email from Testrium.\n\n" +
                    "Your global SMTP settings are configured correctly.\n\nBest regards,\nTestrium");
        } catch (Exception e) {
            throw new RuntimeException("Failed to send test email: " + e.getMessage(), e);
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String orDefault(String value, String fallback) {
        return isBlank(value) ? fallback : value;
    }

    private static int parsePort(String port) {
        try {
            return isBlank(port) ? 587 : Integer.parseInt(port.trim());
        } catch (NumberFormatException e) {
            return 587;
        }
    }
}
