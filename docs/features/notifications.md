# Notifications

Testrium can tell your team when a test run is assigned or finished, by **email** and in **Slack** or **Microsoft Teams**. Each project has its own settings, so different teams can use different mail servers and channels.

Only admins can configure notifications. The icons for them are on each project card on the **Dashboard**.

## Email

Click the **mail icon** on a project card to open the email settings.

| Field | Description |
|---|---|
| **SMTP Host** | e.g. `smtp.gmail.com` |
| **Port** | Usually `587` |
| **Username / Email** | The account that sends the emails |
| **Password** | SMTP password or app password. It's encrypted before it's stored. |
| **From Address** | Optional. Defaults to the username. |
| **TLS** | Enabled (STARTTLS) or disabled |

Use **Send Test Email** to check the settings before you save.

Testrium sends these emails:

| Event | Who gets it |
|---|---|
| A test run is assigned | The person it's assigned to |
| A test run is completed | The assignee and the person who created the run |

Sign-up verification emails (when `EMAIL_VERIFICATION_REQUIRED=true`) also go through the first project that has email configured.

## Slack and Microsoft Teams

Click the **webhook icon** on a project card to open the Slack / Teams settings.

| Field | Description |
|---|---|
| **Slack Incoming Webhook URL** | Create one in Slack under *Apps → Incoming Webhooks* |
| **Microsoft Teams Webhook URL** | Create an incoming webhook connector on the Teams channel |
| **Notify when a run is assigned** | On by default |
| **Notify when a run is completed** | On by default |

You can fill in either or both. Use **Test Slack** and **Test Teams** to send a test message.

Notifications are sent in the background, so a slow mail server or webhook never holds up the app. If a project has nothing configured, Testrium simply skips it.
