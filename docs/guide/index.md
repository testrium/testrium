# Introduction

Testrium is a free, open-source, self-hosted **test case management system** for QA teams, built with Spring Boot and React.

It gives your team one place to write test cases, run them in sprints, and see exactly what passed, without spreadsheets or per-seat SaaS pricing. If you're looking for a TestRail alternative you can run on your own server, this is it.

## What You Can Do

- **Write test cases** with steps, expected results, priority, type and **tags**, organized by project, application and module
- **Import and export** test cases with Excel
- **Run tests** in test runs: assign them, mark results one by one or in bulk, and **clone** a run for the next sprint
- **File JIRA bugs** straight from a failed test
- **Get notified** by email, Slack or Microsoft Teams when a run is assigned or completed
- **Report** on every run with charts, and export to PDF or Excel
- **See every project at once** on the cross-project **Overview** dashboard
- **Store test data** per environment (DEV, QA, STAGING, PROD) and fetch it from your automation
- **Connect automation frameworks** through the REST API

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3.2, Java 17 |
| Frontend | React 18, Vite, Tailwind CSS |
| Database | MySQL 8 (Docker) or H2 (local development) |
| Auth | JWT + Spring Security |
| Deployment | Docker Compose: one app image plus MySQL |

## Choose Your Setup

### I want to use Testrium
→ [Docker Setup](/guide/docker-setup). This is the recommended way to run it. It takes about 5 minutes, and you only need Docker.

### I'm moving from TestRail
→ [Coming from TestRail](/guide/testrail-alternative). An honest comparison, and how to import your TestRail CSV export.

### I want to develop or contribute
→ [Local Development](/guide/local-dev). This runs the backend and frontend separately with hot reload.
