# JIRA Integration

File bugs directly from failed test executions without leaving Testrium.

## Setup

An admin sets up JIRA once per project:

1. On the **Dashboard**, find the project card
2. Click the **JIRA Settings** icon
3. Enter your JIRA details:

| Field | Description |
|---|---|
| **JIRA URL** | `https://your-domain.atlassian.net` |
| **JIRA Project Key** | e.g. `QA`, `BUG` |
| **JIRA Username (Service Account)** | The email of the JIRA account that files the bugs. A service account is best. |
| **JIRA API Token** | Generate one at [id.atlassian.com/manage-profile/security/api-tokens](https://id.atlassian.com/manage-profile/security/api-tokens) |
| **Default Issue Type** | e.g. `Bug`, `Task` |
| **Default Priority** | Priority given to new bugs |

4. Make sure **Enable JIRA integration for this project** is ticked, then save.

::: tip API Token Security
JIRA API tokens are encrypted with AES-128 before being stored in the database. The encryption key is configurable via the `JIRA_ENCRYPTION_KEY` environment variable.
:::

## Creating a Bug

1. In a test run, find a **FAIL** execution
2. Click **Create JIRA Bug**
3. The bug is pre-filled with:
   - **Summary:** `Test Failed: <test case title>`
   - **Description:** the actual result you recorded
4. Edit the text if you like, then click **Create Bug**. The issue is created in your JIRA project.

The new JIRA key (e.g. `BUG-123`) is filled into the execution's **Defect Reference** field, so you can always trace a failure back to its bug.

## Per-Project Configuration

Each project in Testrium can have its own JIRA configuration, pointing to different JIRA projects or instances.
