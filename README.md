# Java 21 Exam Objectives Application (JVue21)

A Dropwizard application with a Vue.js UI for studying Java 21 exam objectives. The application allows users to view Java 21 exam objectives, see example code for each objective, edit the code, and add personal notes.

## Features

- View a list of Java 21 exam objectives
- See example code for each objective
- Edit the example code in a Monaco editor
- Add, edit, and delete notes for each objective
- Persistent storage in PostgreSQL database
- RESTful API for CRUD operations

## Technology Stack

- **Backend**:
  - Java 21
  - Dropwizard 2.0.28
  - Spring JDBC Template 5.3.25
  - PostgreSQL 42.5.4
  - HikariCP 4.0.3

- **Frontend**:
  - Vue.js 3.3.4
  - Vuex 4.1.0
  - Vue Router 4.2.5
  - Monaco Editor 0.44.0
  - Axios 1.6.0

## Prerequisites

- Java 21 JDK
- Maven 3.8+
- PostgreSQL 12+
- Node.js 16+ and pnpm (for frontend development)

## Setup

### Database Setup

1. Create a PostgreSQL database named `jvue21`:

```sql
CREATE DATABASE jvue21;
```

2. The application will automatically create the necessary tables and insert initial data when it starts for the first time.

### Database Schema Management

The application uses Flyway to manage database schema migrations. Migration files are located in the `src/main/resources/db/migration` directory and follow the Flyway naming convention `V{version}__{description}.sql` (e.g., `V1__Create_initial_schema.sql`). These SQL scripts are executed automatically when the application starts.

Flyway maintains a schema history table (`flyway_schema_history`) to track which migrations have been applied, ensuring that each migration script is executed only once. This approach provides reliable, version-controlled database schema evolution.

#### Flyway Configuration

Flyway is configured using the `flyway.config` file in the project root directory. This file contains the following configuration properties:

```properties
# Database connection properties
flyway.url=jdbc:postgresql://localhost:5432/jvue21
flyway.user=postgres
# Password should be set via JVUE21_DB_PASSWORD environment variable
flyway.password=

# Migration locations
flyway.locations=classpath:db/migration

# Schema history table
flyway.table=flyway_schema_history

# Behavior
flyway.baselineOnMigrate=true
flyway.outOfOrder=false
flyway.validateOnMigrate=true
```

The database password is handled securely by reading it from the `JVUE21_DB_PASSWORD` environment variable, similar to the main application configuration.

#### Updating the Database Schema

To update the database schema:

1. Create a new SQL migration file in the `src/main/resources/db/migration` directory
2. Name the file following the convention `V{next_version}__{description}.sql` where:
   - `{next_version}` is the next sequential version number (e.g., if the last file was V1, use V2)
   - `{description}` is a brief description of the changes, with words separated by underscores
3. Add your SQL statements to the file (CREATE TABLE, ALTER TABLE, etc.)
4. Rebuild and restart the application to apply the migration

Example:

```sql
-- File: V2__Add_tags_to_objectives.sql
ALTER TABLE objectives ADD COLUMN tags VARCHAR(255);
```

The migrations will be applied in version order when the application starts.

### Configuration

The application is configured using the `config.yml` file. You may need to update the database connection details:

```yaml
database:
  driverClass: org.postgresql.Driver
  url: jdbc:postgresql://localhost:5432/jvue21
  user: postgres
  # Password should be set via JVUE21_DB_PASSWORD environment variable
  password: ""
```

#### Secure Database Password Configuration

For security reasons, it's recommended to set the database password using an environment variable instead of storing it in the configuration file:

1. Set the `JVUE21_DB_PASSWORD` environment variable with your database password:

   ```bash
   # On Windows
   set JVUE21_DB_PASSWORD=your_password

   # On Windows PowerShell
   $env:JVUE21_DB_PASSWORD = "your_password"

   # On Linux/macOS
   export JVUE21_DB_PASSWORD=your_password
   ```

2. Leave the `password` field empty or with a placeholder in the `config.yml` file.

The application will automatically use the password from the environment variable if it's set, or fall back to the value in the configuration file if the environment variable is not present.

### Building the Application

To build the application, run:

```bash
mvn clean package
```

This will:
1. Download all dependencies
2. Build the backend
3. Install Node.js and pnpm (if not already installed)
4. Build the Vue.js frontend
5. Package everything into a single JAR file

#### Troubleshooting Build Issues

If you encounter issues with dependency resolution during the build process, the application uses a custom DatabaseConfiguration class instead of Dropwizard's DataSourceFactory to avoid dependency conflicts. This allows the application to be built without requiring the dropwizard-jdbc or dropwizard-db dependencies.

### Security and Code Quality

The project includes tools for security vulnerability scanning and code quality analysis.

#### OWASP Dependency Check

OWASP Dependency Check is a tool that identifies project dependencies with known vulnerabilities.

To run the dependency check:

```bash
mvn dependency-check:check
```

This will:
1. Scan all project dependencies for known vulnerabilities
2. Generate an HTML report in `target/dependency-check-report.html`
3. Fail the build if vulnerabilities with CVSS score >= 8 are found

The build will fail if high severity vulnerabilities are found. You can adjust the threshold by modifying the `dependency-check.failBuildOnCVSS` property in the pom.xml file.

#### SonarQube Analysis

SonarQube provides continuous code quality analysis.

To run the SonarQube analysis:

```bash
mvn clean verify sonar:sonar
```

This will:
1. Clean and build the project
2. Run tests
3. Analyze the code with SonarQube
4. Send the results to the SonarQube server at http://greyhawk-33:9000/sonar

You can view the analysis results in the SonarQube dashboard after the analysis completes.

### Running the Application

Before running the application, ensure you have:
1. Built the application using `mvn clean package`
2. Set up the PostgreSQL database as described in the Database Setup section
3. Configured the database connection in `config.yml`

#### Basic Command

To run the application from the command line:

```bash
# Set the database password environment variable first
# On Windows
set JVUE21_DB_PASSWORD=your_password
# On Windows PowerShell
$env:JVUE21_DB_PASSWORD = "your_password"
# On Linux/macOS
export JVUE21_DB_PASSWORD=your_password

# Then run the application
java -jar target/jvue21-1.0-SNAPSHOT.jar server config.yml
```

This command:
- Sets the database password as an environment variable (recommended for security)
- Uses the JAR file created during the build process
- Runs the application in "server" mode (Dropwizard's standard mode for running the application)
- Uses the configuration from `config.yml`

#### Command-Line Options

The application supports the following command-line options:

- `server`: Run the application as an HTTP server (required)
- `check`: Check the configuration file's validity and exit
- `--help`: Display help information

Examples:

```bash
# Run with a specific configuration file
java -jar target/jvue21-1.0-SNAPSHOT.jar server path/to/custom-config.yml

# Check configuration validity
java -jar target/jvue21-1.0-SNAPSHOT.jar check config.yml

# Display help information
java -jar target/jvue21-1.0-SNAPSHOT.jar --help
```

#### Verifying the Application is Running

After starting the application, you should see log output indicating that the application has started successfully. The application will be available at:

- Main application: http://localhost:8080
- Admin interface: http://localhost:8081

You can verify the application is running correctly by:

1. Opening http://localhost:8080 in your browser - you should see the Java 21 Exam Objectives UI
2. Checking the health of the application at http://localhost:8081/healthcheck
3. Viewing application metrics at http://localhost:8081/metrics

#### Troubleshooting

If you encounter issues when running the application:

1. **Database Connection Issues**: 
   - Ensure PostgreSQL is running and the database connection details in `config.yml` are correct
   - Verify that the `JVUE21_DB_PASSWORD` environment variable is set correctly
   - Check that the environment variable is set in the same terminal session where you're running the application
   - For Windows users: environment variables set with `set` are only available in the current command prompt window

2. **Port Conflicts**: If ports 8080 or 8081 are already in use, modify the port settings in `config.yml`

3. **Memory Issues**: If the application runs out of memory, you can allocate more memory using Java options:
   ```bash
   java -Xmx512m -jar target/jvue21-1.0-SNAPSHOT.jar server config.yml
   ```

4. **Environment Variable Issues**: To verify your environment variable is set correctly:
   ```bash
   # On Windows
   echo %JVUE21_DB_PASSWORD%
   # On Windows PowerShell
   echo $env:JVUE21_DB_PASSWORD
   # On Linux/macOS
   echo $JVUE21_DB_PASSWORD
   ```

5. **Logging**: To increase logging verbosity, modify the logging section in `config.yml` to set the root logger to DEBUG

## Development

### Backend Development

The backend is a standard Dropwizard application with the following structure:

- `Jvue21Application.java`: Main application class
- `Jvue21Configuration.java`: Configuration class
- `resources/`: REST API endpoints
- `db/`: Data access objects
- `model/`: Domain models
- `health/`: Health checks

### Frontend Development

The frontend is a Vue.js application located in `src/main/frontend`. To develop the frontend separately:

1. Navigate to the frontend directory:

```bash
cd src/main/frontend
```

2. Install dependencies:

```bash
pnpm install
```

3. Run the development server:

```bash
pnpm run serve
```

4. Build for production:

```bash
pnpm run build
```

## API Endpoints

The application provides the following API endpoints:

- `GET /api/objectives`: Get all objectives
- `GET /api/objectives/{id}`: Get a specific objective
- `PUT /api/objectives/{id}`: Update an objective
- `GET /api/objectives/{objectiveId}/notes`: Get all notes for an objective
- `POST /api/objectives/{objectiveId}/notes`: Create a new note for an objective
- `GET /api/notes/{id}`: Get a specific note
- `PUT /api/notes/{id}`: Update a note
- `DELETE /api/notes/{id}`: Delete a note

## License

This project is licensed under the MIT License.
