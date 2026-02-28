# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

### Build
```bash
mvn clean package          # Full build (backend + frontend → single JAR)
```

### Run
```bash
java -jar target/jvue21-1.0-SNAPSHOT.jar server config.yml
```
Requires `JVUE21_DB_PASSWORD` environment variable set to the PostgreSQL password.

Ports: `8083` (app), `8084` (admin), API at `http://localhost:8083/api/*`

### Frontend (development)
```bash
cd src/main/frontend
pnpm install
pnpm run serve    # Dev server with hot reload
pnpm run build    # Production build
pnpm run lint     # ESLint
```

### Tests
```bash
mvn test                        # All backend tests
mvn test -Dtest=TestClassName   # Single test class
```
Note: The `src/test/java` directory currently contains Java example code files for educational display purposes, not unit tests.

## Architecture

### Full-Stack Structure
- **Backend**: Java 21 + Dropwizard 2.0 REST API
- **Frontend**: Vue.js 3 SPA (built into JAR, served as static assets)
- **Database**: PostgreSQL with Flyway migrations
- **Packaging**: Maven Shade plugin creates a fat JAR with embedded frontend

### Backend Layers
```
Jvue21Application.java          ← Dropwizard bootstrap, wires everything
resources/                       ← Jersey REST controllers (ObjectiveResource, HomeResource)
service/                         ← Business logic (CodeExampleService loads code from classpath)
db/                              ← DAOs using Spring JdbcTemplate (ObjectiveDAO, NoteDAO, TopicDAO)
model/                           ← Domain objects (Objective, Note, Topic)
config/                          ← Dropwizard config classes
health/                          ← Healthchecks (DatabaseHealthCheck)
```

Static assets are served via Dropwizard's `AssetsBundle` with SPA fallback — all non-API routes serve `index.html`.

### Frontend Layers
```
src/main.js                      ← Vue app entry point
src/App.vue                      ← Root component
src/router.js                    ← Vue Router (history mode)
src/store.js                     ← Vuex state
src/views/                       ← Page components (Home.vue, ObjectiveDetail.vue)
src/components/                  ← Reusable components (CodeEditor.vue, NotesList.vue)
```

The Monaco editor (`CodeEditor.vue`) is used to display and edit Java code examples embedded in exam topics.

### Database Schema
Managed by Flyway. Migrations in `src/main/resources/db/migration/`:
- `objectives` — Java 21 exam objectives
- `topics` — Sub-topics with references to example code files
- `notes` — User study notes per objective

### Code Examples
Java example code files live in `src/test/java/` and are loaded at runtime via `CodeExampleService` from the classpath. The example files are packaged into the JAR and served to the frontend on request.

### Key Config Files
| File | Purpose |
|------|---------|
| `config.yml` | Dropwizard runtime config (ports, DB connection) |
| `flyway.config` | DB migration settings |
| `src/main/frontend/package.json` | Frontend deps (`pnpm`) |
| `src/main/frontend/.eslintrc.js` | ESLint (Vue 3 essential + recommended) |
