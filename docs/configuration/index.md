# Configuration Reference

All Testrium settings are environment variables. With Docker Compose, you set them in the `.env` file next to `docker-compose.yml`, then apply them with `docker compose up -d`.

The tables below show what each setting does and the value it gets if you leave it out.

## Image Version

| Variable | Default | Description |
|---|---|---|
| `TESTRIUM_VERSION` | `latest` | Docker image tag to run. Pin it to a release such as `2.2.1` to control when you upgrade. |

## Port & Access

| Variable | Default | Description |
|---|---|---|
| `APP_PORT` | `8080` (`80` in `.env.example`) | Port on your machine where Testrium is served |
| `APP_BASE_URL` | `http://localhost:<APP_PORT>` | The address people open Testrium at, e.g. `https://testrium.example.com`. Used for links in emails. **Set this** when Testrium runs on a real domain. |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:5173,http://localhost` | Comma-separated addresses the browser may open Testrium from. **Add your server's address or domain** when you're not using `http://localhost`. |

## Database

| Variable | Default | Description |
|---|---|---|
| `MYSQL_DATABASE` | `testrium` | Database name |
| `MYSQL_USER` | `testrium` | Database user |
| `MYSQL_PASSWORD` | `testrium123` | **Change this** |
| `MYSQL_ROOT_PASSWORD` | `rootpassword` | **Change this** |

## Security

| Variable | Default | Description |
|---|---|---|
| `JWT_SECRET` | *(insecure placeholder)* | **Required.** At least 32 characters. Generate one with `openssl rand -hex 32`. |
| `JIRA_ENCRYPTION_KEY` | `TestriumJiraKey1` | Encrypts stored JIRA API tokens and SMTP passwords. Must be **exactly 16 characters**. Set it before you configure any integration: changing it later makes saved secrets unreadable. |

## Admin Account

There are no admin environment variables. On first start, Testrium opens a **setup screen** where you create the admin account with your own email and password. After that, the setup screen is locked.

## Registration & Branding

| Variable | Default | Description |
|---|---|---|
| `CLIENT_NAME` | `Testrium` | Name shown in the app |
| `REGISTRATION_ENABLED` | `true` | Let new users sign up themselves |
| `EMAIL_VERIFICATION_REQUIRED` | `false` | Require new users to verify their email (needs SMTP below) |

## Email / SMTP

There are three places to set an SMTP server. Testrium picks one per email:

| Email | SMTP used, in order |
|---|---|
| Sign-up verification | 1. **Settings** page (admin) → 2. `MAIL_SMTP_*` variables → 3. the first project with SMTP |
| Test run assigned / completed | 1. the project's own SMTP → 2. **Settings** page (admin) → 3. `MAIL_SMTP_*` variables |

If none is configured, Testrium skips the email.

The easiest setup is to fill in the SMTP form on the admin **Settings** page (user menu → **Settings**). Use per-project SMTP only when a project needs a different mail server (see [Notifications](/features/notifications)).

The variables below are a fallback, for when you'd rather keep SMTP out of the app. They're only used when the Settings page has no SMTP saved, and they need at least a host, username and password.

| Variable | Default | Description |
|---|---|---|
| `MAIL_SMTP_HOST` | `smtp.gmail.com` | SMTP server |
| `MAIL_SMTP_PORT` | `587` | SMTP port |
| `MAIL_SMTP_USERNAME` | *(empty)* | Account that sends the email |
| `MAIL_SMTP_PASSWORD` | *(empty)* | SMTP password or app password |
| `MAIL_SMTP_FROM` | *(the username)* | From address |
| `MAIL_SMTP_STARTTLS` | `true` | Use STARTTLS |

## Advanced settings

The backend also reads the settings below, but the default `docker-compose.yml` does **not** pass them to the container. To use one with Docker, add it under `app:` → `environment:` in `docker-compose.yml` as well as in `.env`.

| Variable | Default | Description |
|---|---|---|
| `JWT_EXPIRATION` | `86400000` | Login token lifetime in milliseconds (24 hours) |
| `CLIENT_ALLOWED_DOMAINS` | *(empty = all)* | Only allow sign-ups from these email domains, comma-separated (e.g. `company.com`) |

## Example `.env`

```bash
# Image
TESTRIUM_VERSION=latest

# Port & access
APP_PORT=80
APP_BASE_URL=http://localhost
CORS_ALLOWED_ORIGINS=http://localhost

# Database
MYSQL_ROOT_PASSWORD=str0ng_r00t_pass
MYSQL_DATABASE=testrium
MYSQL_USER=testrium
MYSQL_PASSWORD=str0ng_db_pass

# Security
JWT_SECRET=b3c4d5e6f7a8b9c0d1e2f3a4b5c6d7e8f9a0b1c2d3e4f5a6b7c8d9e0f1a2b3c4
JIRA_ENCRYPTION_KEY=MyQaTeamKey12345

# App
CLIENT_NAME=My QA Team
REGISTRATION_ENABLED=true
EMAIL_VERIFICATION_REQUIRED=false
```
