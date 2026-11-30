# Bulk Operations

Update the status of many test executions in one action.

## Why It Matters

In large test runs (100+ test cases), updating each result one by one is slow. Bulk operations let you select a group of tests and give all of them the same status at once.

Common uses:
- Mark all smoke tests as `PASS` once they've been checked
- Block every test in a module when a build is unstable
- Skip tests that are out of scope for this cycle

## How to Use

1. Open a **test run's** execution page
2. Tick the **checkboxes** next to individual tests
3. Or click **Select All** to select every test in the run, or **Select All in Module** to select the run's module
4. Choose a status from the dropdown: Pass, Fail, Blocked, Skipped or Not Executed
5. Click **Update Selected**

All selected tests update in a single request.

## Selected Count

The toolbar shows how many tests are selected, so you always know what will change before you apply the update. Use **Clear Selection** to start over.

You can do the same thing from your automation with the [bulk update API](/api/#bulk-update-executions).
