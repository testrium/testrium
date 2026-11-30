# Test Run Execution

A **test run** is a set of test cases you execute together in one testing cycle, such as a sprint, a release or a regression pass.

## Creating a Test Run

1. Go to **Test Runs**
2. Click **New Test Run**
3. Pick the project and select the test cases to include
4. Assign it to a team member (optional). They're notified if [notifications](/features/notifications) are set up.
5. Create the run, then open it to start executing

## Executing Tests

Each test case in the run can be updated with:

| Field | Description |
|---|---|
| **Status** | `PASS` · `FAIL` · `BLOCKED` · `SKIPPED` · `NOT_EXECUTED` |
| **Actual Result** | What actually happened |
| **Comments** | Notes or observations |
| **Execution Time** | Minutes taken to execute |
| **Defect Reference** | Bug ID or JIRA ticket |

To update many tests at once, use [Bulk Operations](/features/bulk-operations).

## Run Statuses

| Status | Description |
|---|---|
| `NOT_STARTED` | Run created but not yet begun |
| `IN_PROGRESS` | Actively being executed |
| `COMPLETED` | All test cases have a result |

## Progress Tracking

The test run list and the execution page show live progress, with pass, fail, blocked and skipped counts.

## Editing a Run

Click the **pencil icon** on a test run row to change its name, description or assignee.

## Cloning a Run

Repeating the same tests every sprint? Click the **copy icon** on a test run row, give the new run a name, and Testrium creates a fresh copy with the same test cases. The clone starts as `NOT_STARTED`, with every test reset to `NOT_EXECUTED`.

## JIRA Integration

On any failed test, click **Create JIRA Bug** to file a bug directly, pre-filled with the test case details and actual result.

[JIRA Integration →](/features/jira-integration)
