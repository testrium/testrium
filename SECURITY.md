# Security Policy

## Supported versions

Security fixes go into the latest release. If you run an older version, upgrade to the latest `2.x` release to get them.

| Version | Supported |
| ------- | --------- |
| 2.x (latest) | ✅ |
| 1.x | ❌ |

## Reporting a vulnerability

**Please don't report security problems in public issues, pull requests or discussions.**

Report them privately through GitHub instead:

1. Go to the [Security tab](https://github.com/testrium/testrium/security) of this repository.
2. Click **Report a vulnerability**.
3. Describe the problem: what's affected, how to reproduce it, and what an attacker could do with it. A proof of concept helps if you have one.

Only the maintainers can see your report.

## What happens next

- We aim to acknowledge your report within **7 days**.
- We'll confirm the problem, work on a fix, and keep you posted in the advisory thread.
- When a fix ships, we publish a security advisory and credit you, unless you'd rather stay anonymous.

Testrium is maintained by volunteers, so please give us a reasonable amount of time to fix a problem before you disclose it publicly.

## Scope

In scope: the Testrium backend, frontend, Docker image and the default `docker-compose.yml` setup.

Out of scope: problems that need an already-compromised server or admin account, weak passwords you chose yourself, and setups that expose Testrium to the internet without the hardening steps in the [configuration docs](https://testrium.github.io/testrium/configuration/) (for example, keeping the default `JWT_SECRET`).
