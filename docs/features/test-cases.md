# Test Case Management

The foundation of Testrium — create and manage test cases with all the details your team needs.

## Creating Test Cases

Each test case supports:

| Field | Options |
|---|---|
| **Title** | Free text |
| **Description** | Detailed description |
| **Preconditions** | Setup steps required before testing |
| **Steps** | Step-by-step test instructions |
| **Expected Result** | What should happen |
| **Priority** | `LOW` · `MEDIUM` · `HIGH` · `CRITICAL` |
| **Type** | `FUNCTIONAL` · `INTEGRATION` · `REGRESSION` · `SMOKE` · `PERFORMANCE` · `SECURITY` · `UI` · `API` |
| **Status** | `ACTIVE` · `DRAFT` · `DEPRECATED` |
| **Is Automated** | Flag for automated test cases |
| **Is Regression** | Flag for regression suite |
| **Tags** | Free-form labels such as `smoke`, `regression`, `critical`, `e2e` |

## Tags

Tags let you slice test cases any way your team needs, beyond priority and type.

- Type a tag and press **Enter** or **comma** to add it. **Backspace** removes the last one.
- Testrium suggests tags already used in the project, plus common ones like `smoke`, `regression`, `sanity` and `e2e`.
- Tags are stored in lowercase, trimmed, and limited to 50 characters.
- Click any tag chip on a test case to filter the list by that tag.

## Organization

Test cases belong to a **Project** and can be assigned to a **Module** within an **Application**. This gives you a clean hierarchy:

```
Project
└── Application
    └── Module
        └── Test Cases
```

## Bulk Import

Import test cases in bulk from Excel (`.xlsx`, `.xls`) or CSV files. This is also the easiest way to move over from another tool: export your cases to Excel there, then import them here.

1. Click **Bulk Import** on the Test Cases page and download the template
2. Fill in your test cases
3. Upload the file. Testrium validates and imports every row.
4. Review the import report (how many succeeded, and why any failed)

See the [Bulk Import Guide](https://github.com/testrium/testrium/blob/master/BULK_IMPORT_GUIDE.md) for the column format.

## Export to Excel

Click **Export Excel** on the Test Cases page to download the test cases you're currently looking at. The export respects your active filters, and the file is named `TestCases_Export_YYYYMMDD.xlsx`.

The file includes ID, title, application, module, type, priority, status, description, preconditions, steps, expected result, automated and regression flags, tags, and who created it and when.

## Search & Filter

Search by text, and filter test cases by:
- Project, application and module
- Status
- Priority
- Automated / not automated
- Regression / not regression
- Tag
