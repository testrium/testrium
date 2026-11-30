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

Email is configured **per project in the app**, not with environment variables. An admin sets the SMTP server on each project card (see [Notifications](/features/notifications)). Test run emails use that project's server. Sign-up verification emails use the first project that has SMTP configured.

::: info MAIL_SMTP_* variables
`.env.example` still lists `MAIL_SMTP_HOST`, `MAIL_SMTP_USERNAME` and `MAIL_SMTP_PASSWORD`, but the current version doesn't use them to send email. Leave them empty and use the per-project settings.
:::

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
