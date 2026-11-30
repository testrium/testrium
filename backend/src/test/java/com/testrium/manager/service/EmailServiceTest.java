// Copyright 2025-2026 Mohammad Saddam Hossain and the Testrium contributors
// SPDX-License-Identifier: Apache-2.0

package com.testrium.manager.service;

import com.testrium.manager.entity.ProjectEmailConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the SMTP selection order in {@link EmailService}. Uses hand-written fakes instead of
 * Mockito so the tests also run on JDKs newer than the bundled Mockito supports.
 */
class EmailServiceTest {

    /** In-memory stand-in for the per-project SMTP config store. */
    static class FakeProjectConfigs extends ProjectEmailConfigService {
        ProjectEmailConfig byProject;   // returned for any projectId (null = none)
        ProjectEmailConfig firstConfigured;

        @Override public Optional<ProjectEmailConfig> getConfigEntity(Long projectId) {
            return byProject != null && projectId.equals(byProject.getProjectId())
                    ? Optional.of(byProject) : Optional.empty();
        }
        @Override public Optional<ProjectEmailConfig> findFirstConfigured() {
            return Optional.ofNullable(firstConfigured);
        }
        @Override public String decryptPassword(String encrypted) { return "plain-" + encrypted; }
    }

    /** In-memory stand-in for the admin Settings SMTP. */
    static class FakeSettings extends SettingsService {
        String host = "", username = "", password = "", from = "";
        @Override public String getSmtpHost() { return host; }
        @Override public int getSmtpPort() { return 587; }
        @Override public String getSmtpUsername() { return username; }
        @Override public String getSmtpPassword() { return password; }
        @Override public String getSmtpFrom() { return from.isBlank() ? username : from; }
        @Override public boolean isSmtpTls() { return true; }
    }

    /** Records messages instead of connecting to an SMTP server. */
    static class RecordingSender extends JavaMailSenderImpl {
        final List<SimpleMailMessage> sent = new ArrayList<>();
        @Override public void send(SimpleMailMessage... messages) { sent.addAll(List.of(messages)); }
    }

    private FakeProjectConfigs projectConfigs;
    private FakeSettings settings;

    @BeforeEach
    void setUp() {
        projectConfigs = new FakeProjectConfigs();
        settings = new FakeSettings();
    }

    private EmailService service(boolean envConfigured) {
        return service(envConfigured, "", "");
    }

    private EmailService service(boolean envConfigured, String baseUrl, String port) {
        return new EmailService(projectConfigs, settings,
                envConfigured ? "smtp.env.test" : "smtp.gmail.com",
                "2525",
                envConfigured ? "env-user@example.com" : "",
                envConfigured ? "env-pass" : "",
                "",
                "true",
                baseUrl, port);
    }

    private void adminSettingsConfigured() {
        settings.host = "smtp.admin.test";
        settings.username = "admin-user@example.com";
        settings.password = "admin-pass";
        settings.from = "noreply@example.com";
    }

    private static ProjectEmailConfig projectConfig(long projectId, String host, boolean enabled) {
        ProjectEmailConfig c = new ProjectEmailConfig();
        c.setProjectId(projectId);
        c.setSmtpHost(host);
        c.setSmtpPort("465");
        c.setSmtpUsername("project-user@example.com");
        c.setSmtpPassword("encrypted");
        c.setTls("false");
        c.setEnabled(enabled);
        return c;
    }

    // ── Global SMTP (verification email) ────────────────────────────────────

    @Test
    @DisplayName("global: admin Settings SMTP wins over env vars and project SMTP")
    void global_prefersAdminSettings() {
        adminSettingsConfigured();
        projectConfigs.firstConfigured = projectConfig(1L, "smtp.project.test", true);

        EmailService.SmtpSettings smtp = service(true).resolveGlobalSmtp().orElseThrow();

        assertEquals("smtp.admin.test", smtp.host());
        assertEquals("admin-pass", smtp.password());
        assertEquals("noreply@example.com", smtp.from());
    }

    @Test
    @DisplayName("global: falls back to MAIL_SMTP_* env vars when admin Settings are empty")
    void global_fallsBackToEnvironment() {
        projectConfigs.firstConfigured = projectConfig(1L, "smtp.project.test", true);

        EmailService.SmtpSettings smtp = service(true).resolveGlobalSmtp().orElseThrow();

        assertEquals("smtp.env.test", smtp.host());
        assertEquals(2525, smtp.port());
        assertEquals("env-user@example.com", smtp.from(), "from defaults to the username");
    }

    @Test
    @DisplayName("global: admin Settings without a password are not used")
    void global_ignoresIncompleteAdminSettings() {
        adminSettingsConfigured();
        settings.password = "";

        assertEquals("smtp.env.test", service(true).resolveGlobalSmtp().orElseThrow().host());
    }

    @Test
    @DisplayName("global: falls back to the first configured project SMTP last")
    void global_fallsBackToFirstProject() {
        projectConfigs.firstConfigured = projectConfig(7L, "smtp.project.test", true);

        EmailService.SmtpSettings smtp = service(false).resolveGlobalSmtp().orElseThrow();

        assertEquals("smtp.project.test", smtp.host());
        assertEquals(465, smtp.port());
        assertEquals("plain-encrypted", smtp.password());
        assertFalse(smtp.tls());
    }

    @Test
    @DisplayName("global: nothing configured resolves to empty and no email is sent")
    void global_nothingConfigured() {
        EmailService svc = service(false);
        assertTrue(svc.resolveGlobalSmtp().isEmpty());
        svc.sendVerificationEmail("user@example.com", "token"); // must not throw
    }

    // ── Project SMTP (test run notifications) ───────────────────────────────

    @Test
    @DisplayName("project: the project's own SMTP wins over admin Settings")
    void project_prefersProjectSmtp() {
        adminSettingsConfigured();
        projectConfigs.byProject = projectConfig(5L, "smtp.project.test", true);

        assertEquals("smtp.project.test", service(true).resolveProjectSmtp(5L).orElseThrow().host());
    }

    @Test
    @DisplayName("project: no project SMTP falls back to admin Settings")
    void project_fallsBackToAdminSettings() {
        adminSettingsConfigured();

        assertEquals("smtp.admin.test", service(true).resolveProjectSmtp(5L).orElseThrow().host());
    }

    @Test
    @DisplayName("project: disabled project SMTP falls back to env vars")
    void project_disabledFallsBackToEnvironment() {
        projectConfigs.byProject = projectConfig(5L, "smtp.project.test", false);

        assertEquals("smtp.env.test", service(true).resolveProjectSmtp(5L).orElseThrow().host());
    }

    @Test
    @DisplayName("project: does not borrow another project's SMTP")
    void project_doesNotUseOtherProjects() {
        projectConfigs.firstConfigured = projectConfig(1L, "smtp.other.test", true);

        assertTrue(service(false).resolveProjectSmtp(5L).isEmpty());
    }

    @Test
    @DisplayName("project test email uses only the project's SMTP")
    void projectTestEmail_requiresProjectSmtp() {
        adminSettingsConfigured();
        EmailService svc = service(true);
        assertThrows(RuntimeException.class, () -> svc.sendTestEmailForProject(5L, "a@example.com"));
    }

    @Test
    @DisplayName("global test email uses only the admin Settings SMTP")
    void globalTestEmail_requiresAdminSettings() {
        EmailService svc = service(true);
        assertThrows(RuntimeException.class, () -> svc.sendTestEmailGlobal("a@example.com"));
    }

    @Test
    @DisplayName("verification email is sent through the resolved global SMTP")
    void verificationEmail_isSentWithBaseUrlLink() {
        adminSettingsConfigured();
        RecordingSender sender = new RecordingSender();
        EmailService svc = new EmailService(projectConfigs, settings, "", "", "", "", "", "true",
                "https://testrium.example.com/", "") {
            @Override
            JavaMailSender buildSender(SmtpSettings smtp) {
                assertEquals("smtp.admin.test", smtp.host());
                return sender;
            }
        };

        svc.sendVerificationEmail("user@example.com", "abc");

        assertEquals(1, sender.sent.size());
        SimpleMailMessage m = sender.sent.get(0);
        assertTrue(m.getText().contains("https://testrium.example.com/verify-email?token=abc"), m.getText());
        assertEquals("noreply@example.com", m.getFrom());
    }

    @Test
    @DisplayName("project email with no SMTP anywhere sends nothing")
    void projectEmail_nothingConfigured_sendsNothing() {
        RecordingSender sender = new RecordingSender();
        EmailService svc = new EmailService(projectConfigs, settings, "", "", "", "", "", "true", "", "") {
            @Override
            JavaMailSender buildSender(SmtpSettings smtp) { return sender; }
        };

        svc.sendAsync(5L, "user@example.com", "subject", "body");

        assertTrue(sender.sent.isEmpty());
    }

    // ── Base URL ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("base URL: APP_BASE_URL is used, trailing slashes removed")
    void baseUrl_explicit() {
        assertEquals("https://qa.example.com", service(false, "https://qa.example.com//", "80").baseUrl());
    }

    @Test
    @DisplayName("base URL: derived from APP_PORT when APP_BASE_URL is blank")
    void baseUrl_fromPort() {
        assertEquals("http://localhost", service(false, "", "80").baseUrl());
        assertEquals("http://localhost:8080", service(false, " ", "8080").baseUrl());
    }

    @Test
    @DisplayName("base URL: Vite dev server when nothing is set")
    void baseUrl_devDefault() {
        assertEquals("http://localhost:5173/verify-email?token=t", service(false).verificationLink("t"));
    }
}
