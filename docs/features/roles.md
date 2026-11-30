# Roles & Permissions

Testrium has two levels of roles: one for the **whole site**, and one for **each project** a person belongs to.

## Site roles

| Role | What they can do |
|---|---|
| **Admin** | Everything. Sees all projects, creates projects, manages users (the **Users** page), and configures JIRA, email and Slack/Teams on each project. |
| **User** | Sees and works in the projects they've been added to |

The first admin is created on the setup screen when Testrium starts for the first time.

## Project roles

Admins add people to a project from the project card on the **Dashboard**, and give each one a role:

| Role | What they can do |
|---|---|
| **Lead** | Everything a Member can, plus manage the project's applications |
| **Member** | Write and run test cases, record results, and view reports |
| **Viewer** | A label for stakeholders who mainly follow results. In the current version Viewers have the same access as Members. |

People only see the projects they belong to, on every page: test cases, test runs, reports and the cross-project **Overview**.

## Security

- Passwords are hashed with BCrypt.
- Logins use JWT tokens, valid for 24 hours by default.
- JIRA API tokens and SMTP passwords are encrypted before they're stored.
