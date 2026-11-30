---
title: Testrium vs TestRail
description: A free, open-source, self-hosted TestRail alternative. An honest feature comparison and a step-by-step guide to moving your test cases from TestRail to Testrium.
---

# Testrium vs TestRail

TestRail is the best-known test case management tool, and it's a good one. It's also sold per user, so the bill grows with every tester you add, and running it on your own server means buying a separate Server license.

Testrium covers the core of what most QA teams use TestRail for: test cases, test runs, results and reports. It's free, Apache 2.0 licensed, and runs on your own server with one `docker compose` command. This page is an honest look at where the two overlap, where TestRail does more, and how to move your test cases across.

## At a glance

| | Testrium | TestRail |
|---|---|---|
| Price | Free | Paid, per user |
| License | Open source (Apache 2.0) | Proprietary |
| Hosting | Self-hosted, Docker Compose | Cloud, or a paid Server edition |
| Your data | Stays in your own MySQL database | On TestRail's cloud unless you buy Server |
| Source code | Public, you can audit and change it | Closed |
| Setup time | About 5 minutes ([Docker setup](/guide/docker-setup)) | Sign-up (cloud) or installer (Server) |

## Feature comparison

| Feature | Testrium | TestRail |
|---|---|---|
| Test cases with steps, expected results, priority, type | ✅ | ✅ |
| Organize by project and section/module | ✅ Project → application → module | ✅ Project → suite → section |
| Tags | ✅ | ✅ (labels) |
| Attachments on test results | ✅ | ✅ |
| Import from CSV / Excel | ✅ Including TestRail's CSV export | ✅ |
| Export to Excel | ✅ | ✅ |
| Test runs with assignees | ✅ | ✅ |
| Bulk-update results | ✅ | ✅ |
| Clone a run for the next sprint | ✅ | ✅ (rerun) |
| Run reports with PDF / Excel export | ✅ | ✅ |
| Cross-project dashboard | ✅ [Overview](/features/reports) | ✅ |
| Jira: file a bug from a failed test | ✅ | ✅ |
| Email notifications | ✅ | ✅ |
| Slack and Microsoft Teams notifications | ✅ Built in | Check TestRail's integrations |
| REST API for automation results | ✅ [Automation API](/api/) | ✅ |
| Test data per environment (DEV/QA/STAGING/PROD) | ✅ [Built in](/features/test-data) | ❌ |
| Role-based access per project | ✅ Admin, lead, member | ✅ Custom roles |
| Milestones and test plans | ❌ | ✅ |
| Custom fields | ❌ | ✅ |
| Test case change history | ❌ | ✅ |
| Audit log | ❌ | ✅ (Enterprise) |
| SSO (SAML) | ❌ | ✅ (Enterprise) |
| Official CLI for uploading automation results | ❌ | ✅ |

### Where TestRail is the better pick

Be clear-eyed about this before you switch. If your team plans releases around **milestones and test plans**, depends on **custom fields**, or needs **SSO and audit trails** for compliance, TestRail does that today and Testrium doesn't yet. Large enterprises with dedicated tool budgets are TestRail's home turf.

### Where Testrium is the better pick

- **Small and mid-sized QA teams** who need cases, runs and reports, and don't want a per-seat bill
- **Teams that must keep data in-house**: regulated industries, air-gapped networks, or anyone who'd rather not send their test plans to a SaaS vendor
- **Teams who want to change the tool**: the source is open, so you can add the field or report you need
- **Automation-heavy teams** who want environment-specific test data and result updates in the same API

Missing something you need? [Open a feature request](https://github.com/testrium/testrium/issues/new). Milestones and custom fields are the most-requested gaps, and requests decide what gets built next.

## Moving from TestRail to Testrium

Testrium's bulk import reads TestRail's CSV export directly, so you can bring your test cases across without rewriting them.

### 1. Export from TestRail

1. In TestRail, open the test suite (or project, for single-suite projects) you want to move
2. Choose **Export → CSV**
3. Pick **one row per test case**, not one row per step
4. Include at least these columns: **Title**, **Section**, **Priority**, **Type**, **Preconditions**, **Steps**, **Expected Result**. Add **Automation Type** if you use it.

::: tip Use the Text template
Testrium imports the `Steps` and `Expected Result` columns as text. Cases written with TestRail's **Test Case (Text)** template come across as they are. For cases using **Test Case (Steps)** (separated steps), check a few imported cases afterwards, because the step-by-step columns aren't mapped.
:::

### 2. Prepare Testrium

1. [Install Testrium](/guide/docker-setup) if you haven't yet
2. Create a **project**, and an **application** inside it, for the cases to land in

### 3. Import

1. Open **Test Cases** and click **Bulk Import**
2. Choose your project and application, and upload the CSV
3. Read the import report: how many cases were imported, skipped or failed, and why

### How columns are mapped

| TestRail column | Becomes in Testrium |
|---|---|
| Title | Title (required) |
| Section | Module. Missing modules are created for you. |
| Priority | Priority: Critical, High, Medium or Low. Anything else becomes Medium. |
| Type | Type, if it matches a Testrium type. Otherwise it's guessed from Automation Type, then defaults to Functional. |
| Automation Type | Sets the **automated** flag, and helps pick the type |
| Preconditions | Preconditions |
| Steps | Steps (`N/A` if empty) |
| Expected Result | Expected result (`N/A` if empty) |
| Description | Description |

### What to know before you import

- **Only test cases move.** Runs, result history, milestones and attachments stay in TestRail. Keep your TestRail export or account for historic results.
- **Nested sections are flattened.** Each case lands in a module named after its own section, without the parent sections above it.
- **Duplicate titles are skipped.** If a case with the same title already exists in the project, that row is skipped and listed in the import report, so it's safe to re-run an import.
- **Try a small export first.** Import one section, check the result, then do the rest.

See the [Bulk Import Guide](https://github.com/testrium/testrium/blob/master/BULK_IMPORT_GUIDE.md) for the full column format, including the Excel template.

## Try it

```bash
mkdir testrium && cd testrium
curl -O https://raw.githubusercontent.com/testrium/testrium/master/docker-compose.yml
curl -o .env https://raw.githubusercontent.com/testrium/testrium/master/.env.example
# set JWT_SECRET, MYSQL_ROOT_PASSWORD and MYSQL_PASSWORD in .env
docker compose up -d
```

Then open [http://localhost](http://localhost). The full walkthrough is in [Docker Setup](/guide/docker-setup).

<small>TestRail is a trademark of its owner. Testrium is not affiliated with or endorsed by TestRail. This comparison reflects publicly available information at the time of writing. If something here is out of date, please [let us know](https://github.com/testrium/testrium/issues/new).</small>
