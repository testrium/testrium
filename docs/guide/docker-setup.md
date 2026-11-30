# Docker Setup

This is the recommended way to run Testrium. All you need is Docker. You don't need Java, Node.js or a separate database.

## Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/), or Docker Engine with the Compose plugin on Linux

## Step 1: Download the files

```bash
mkdir testrium && cd testrium
curl -O https://raw.githubusercontent.com/testrium/testrium/master/docker-compose.yml
curl -o .env https://raw.githubusercontent.com/testrium/testrium/master/.env.example
```

This gives you `docker-compose.yml` and a `.env` file with every setting already listed.

## Step 2: Set your secrets

Open `.env` and change at least these three values:

| Setting | What to put there |
|---|---|
| `JWT_SECRET` | Any long random string (32+ characters) |
| `MYSQL_ROOT_PASSWORD` | A password for the database's root user |
| `MYSQL_PASSWORD` | A password for the app's database user |

::: warning Change the defaults
Never run Testrium with the example `JWT_SECRET` or passwords. You can generate a strong secret with:
```bash
openssl rand -hex 32
```
:::

## Step 3: Start it

```bash
docker compose up -d
```

This starts two containers:
- **testrium-db**: MySQL 8
- **testrium**: the Testrium app (frontend and backend in one image)

The first start takes a minute while MySQL initializes.

## Step 4: Open Testrium

Open **[http://localhost](http://localhost)** in your browser.

On first start, Testrium shows a **setup screen** where you create the admin account with your own email and password. After that, log in with those credentials.

::: tip Port
The port comes from `APP_PORT` in `.env`, which is `80` in the example file. If port 80 is already taken, set `APP_PORT=8080` and open http://localhost:8080 instead.
:::

## Running on a server

If you open Testrium from anything other than `http://localhost`, such as a server's IP or your own domain, add that address to `CORS_ALLOWED_ORIGINS` in `.env`, or login requests will be blocked:

```bash
CORS_ALLOWED_ORIGINS=https://testrium.example.com
```

Separate several addresses with commas. Then restart with `docker compose up -d`.

## Useful Commands

```bash
# View app logs
docker compose logs -f app

# Stop (your data is kept)
docker compose down

# Stop and delete all data
docker compose down -v

# Update to the latest version
docker compose pull && docker compose up -d
```

## Pinning a version

By default Docker pulls the `latest` image. To stay on a specific release, set `TESTRIUM_VERSION` in `.env`:

```bash
TESTRIUM_VERSION=2.2.1
```

All releases are listed on the [releases page](https://github.com/testrium/testrium/releases).

## Data Persistence

Your data lives in two Docker volumes, so it survives restarts and updates:

| Volume | Contents |
|---|---|
| `mysql_data` | The MySQL database |
| `uploads_data` | Uploaded attachments |

To back up the database:

```bash
docker exec testrium-db mysqldump -u testrium -p testrium > backup.sql
```
