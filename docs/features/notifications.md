# Notifications

Testrium can tell your team when a test run is assigned or finished, by **email** and in **Slack** or **Microsoft Teams**.

Only admins can configure notifications.

## Email

Email needs an SMTP server. You can set one for the whole app, and override it per project.

### Global SMTP

Open the user menu (top right) and choose **Settings**. Fill in the **Email (SMTP)** form and save, then use **Send Test Email** to check it.

This server sends sign-up verification emails, and test run emails for every project that has no SMTP of its own. If you leave it empty, Testrium falls back to the `MAIL_SMTP_*` environment variables (see [Configuration](/configuration/#email-smtp)).

### Per-project SMTP

To send a project's emails through a different server, click the **mail icon** on its project card on the **Dashboard**.

| Field | Description |
|---|---|
| **SMTP Host** | e.g. `smtp.gmail.com` |
| **Port** | Usually `587` |
| **Username / Email** | The account that sends the emails |
| **Password** | SMTP password or app password. It's encrypted before it's stored. |
| **From Address** | Optional. Defaults to the username. |
| **TLS** | Enabled (STARTTLS) or disabled |

Use **Send Test Email** to check the settings before you save. This tests the project's own SMTP only.

Testrium sends these emails:

| Event | Who gets it |
|---|---|
| A test run is assigned | The person it's assigned to |
| A test run is completed | The assignee and the person who created the run |

Test run emails go through the project's own SMTP. If the project has none, they use the global SMTP instead.

Sign-up verification emails (when `EMAIL_VERIFICATION_REQUIRED=true`) use the global SMTP. If there isn't one, they go through the first project that has email configured. The link in them points at `APP_BASE_URL`.

## Slack and Microsoft Teams

Click the **webhook icon** on a project card to open the Slack / Teams settings.

| Field | Description |
|---|---|
| **Slack Incoming Webhook URL** | Create one in Slack under *Apps → Incoming Webhooks* |
| **Microsoft Teams Webhook URL** | Create an incoming webhook connector on the Teams channel |
| **Notify when a run is assigned** | On by default |
| **Notify when a run is completed** | On by default |

You can fill in either or both. Use **Test Slack** and **Test Teams** to send a test message.

Notifications are sent in the background, so a slow mail server or webhook never holds up the app. If no SMTP or webhook applies, Testrium simply skips it.
