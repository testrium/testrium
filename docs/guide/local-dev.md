# Local Development

For contributors who want to run Testrium from source without Docker.

## Prerequisites

- Java JDK 17+
- Maven 3.9+
- Node.js 18+
- Git

## Clone the Repository

```bash
git clone https://github.com/testrium/testrium.git
cd testrium
```

## Backend

The backend uses a file-based H2 database by default, so you don't need MySQL for local development.

```bash
cd backend
mvn spring-boot:run
```

The backend starts at **http://localhost:8080**.

## Frontend

In a second terminal, from the project root:

```bash
npm install
npm run dev
```

The frontend starts at **http://localhost:5173**. It calls the backend at `http://localhost:8080/api` by default, so you don't need any extra configuration.

To point the frontend at a different backend, create a `.env.local` file in the project root:

```bash
VITE_API_BASE_URL=http://my-backend:8080/api
```

## First Run: Create the Admin

Open http://localhost:5173. Testrium shows a **setup screen** where you create the first admin account. After that, the setup screen is locked.

## H2 Console (Dev Only)

To browse the H2 database while debugging, start the backend with the console enabled:

```bash
H2_CONSOLE_ENABLED=true mvn spring-boot:run
```

Then open **http://localhost:8080/h2-console** and use:
- JDBC URL: `jdbc:h2:file:./data/testrium`
- Username: `sa`
- Password: *(empty)*

::: warning
Never enable the H2 console in production.
:::

## Building the Docs Site

The documentation you're reading lives in `docs/` and is built with VitePress:

```bash
cd docs
npm install
npm run dev
```
