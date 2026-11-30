# Contributing to Testrium

Thanks for wanting to help. New contributors are very welcome. You don't have to be an expert, and small fixes count: a typo in the docs is a real contribution.

By taking part you agree to follow our [Code of Conduct](./CODE_OF_CONDUCT.md).

## Ways to help

- **Report a bug.** [Open a bug report](https://github.com/testrium/testrium/issues/new?template=bug_report.yml). Steps to reproduce and your Testrium version help most.
- **Suggest a feature.** [Open a feature request](https://github.com/testrium/testrium/issues/new?template=feature_request.yml), or start a thread in [Discussions](https://github.com/testrium/testrium/discussions) if the idea is still rough.
- **Fix something.** Issues labeled [`good first issue`](https://github.com/testrium/testrium/labels/good%20first%20issue) are a good start, and [`help wanted`](https://github.com/testrium/testrium/labels/help%20wanted) ones are a step up.
- **Improve the docs.** The docs site lives in [`docs/`](./docs) and is built with VitePress.

Found a security problem? Don't open an issue. Follow the [security policy](./SECURITY.md) instead.

## Before you start

Comment on the issue you want to work on so others know you're on it. For anything bigger than a small fix, describe your plan in the issue first. That way nobody spends a weekend on a change that doesn't fit.

## Run it locally

You need **Java 17+**, **Maven 3.9+** and **Node.js 18+**. Run the backend and frontend in two terminals:

```bash
# Terminal 1: backend on http://localhost:8080 (uses a local H2 database, no MySQL needed)
cd backend
mvn spring-boot:run
```

```bash
# Terminal 2: frontend on http://localhost:5173
npm install
npm run dev
```

To work on the docs site:

```bash
cd docs
npm install
npm run dev
```

See the [project layout](./README.md#contributing) in the README for where things live, and [ARCHITECTURE.md](./ARCHITECTURE.md) for how the pieces fit together.

## Making a change

1. **Fork** the repo and create a branch from `master` (for example `fix/login-redirect` or `feat/test-templates`).
2. **Keep it focused.** One pull request per fix or feature is much easier to review.
3. **Add the license header** to every new Java, JS or JSX file:

   ```js
   // Copyright 2025-2026 Mohammad Saddam Hossain and the Testrium contributors
   // SPDX-License-Identifier: Apache-2.0
   ```

4. **Add tests** for backend logic where you can (`backend/src/test/`).
5. **Update the docs** if you change behaviour or configuration, and add a line to [CHANGELOG.md](./CHANGELOG.md) under `[Unreleased]` for user-facing changes.

## Check your change

Run these before opening a pull request. CI runs the same checks, plus a Docker image build:

```bash
npm run lint            # frontend lint
npm run build           # frontend build
cd backend && mvn test  # backend tests
```

## Open a pull request

- Open it against `master` and fill in the pull request template.
- Use a [conventional commit](https://www.conventionalcommits.org/) title: `feat:`, `fix:`, `docs:`, `test:`, `chore:`… The title becomes the squash commit message.
- Link the issue it closes, for example `Closes #12`.
- If this is your first contribution, a maintainer has to approve the CI run before it starts. That's a GitHub safety rule, not a sign that something is wrong.

A maintainer will review your pull request. Small follow-up suggestions may be handled in a separate issue rather than blocking your PR.

## License

By contributing, you agree that your contributions are licensed under the [Apache License 2.0](./LICENSE.txt), the same license as the project.
