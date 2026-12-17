# DevConnect - Lab 01

## Setup and Database Instructions
1. **Requirements:** Java 17+ and Maven (or use the included `./mvnw` wrapper).
2. **Database Configuration:** Configured in `src/main/resources/application.properties` using file-based H2 (`jdbc:h2:file:./data/devconnectdb`) with `spring.jpa.hibernate.ddl-auto=update`. Data is persisted to `./data/` on disk and survives application restarts.
   - H2 Console is enabled at `http://localhost:8080/h2-console`.
   - PostgreSQL driver is also included in `pom.xml` if you want to switch `spring.datasource.*` properties to a local PostgreSQL instance.
3. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
4. **Run tests:**
   ```bash
   ./mvnw test
   ```

## Endpoint List

### Health
- `GET /health` - Basic health check string
- `GET /api/v1/status` - Application status map

### Developers (`/api/v1/developers`)
- `POST /api/v1/developers` - Create a developer (`201 Created`, or `409 Conflict` on duplicate email/phone)
- `GET /api/v1/developers` - List all developers (`200 OK`)
- `GET /api/v1/developers/{id}` - Get developer by ID (`200 OK`, or `404 Not Found`)
- `GET /api/v1/developers/search?skill={skill}` - Search developers by skill (`200 OK`)
- `PUT /api/v1/developers/{id}` - Full update of developer (`200 OK`, `404 Not Found`, or `409 Conflict`)
- `PATCH /api/v1/developers/{id}` - Partial update of developer (`200 OK`, `404 Not Found`, or `409 Conflict`)

### Projects (`/api/v1/projects`)
- `POST /api/v1/projects` - Create a project (`201 Created`, `404 Not Found` if owner/member ID missing, or `409 Conflict` on duplicate title)
- `GET /api/v1/projects` - List all projects (`200 OK`)
- `GET /api/v1/projects/{id}` - Get project by ID (`200 OK`, or `404 Not Found`)
- `GET /api/v1/projects/search?skill={skill}` - Search projects by skill (`200 OK`)
- `GET /api/v1/projects/developer/{developerId}` - List projects where developer is owner or member (`200 OK`, or `404 Not Found` if developer ID does not exist)
- `PUT /api/v1/projects/{id}` - Full update of project (`200 OK`, or `404 Not Found`)
- `PATCH /api/v1/projects/{id}` - Partial update of project (`200 OK`, or `404 Not Found`)

## Request and Response DTO Descriptions

### Developer DTOs
- **`CreateDeveloperRequest` / `UpdateDeveloperRequest` / `PatchDeveloperRequest`:**
  - `name` (`String`)
  - `email` (`String`)
  - `phoneNumber` (`String`)
  - `bio` (`String`)
  - `skills` (`List<String>`)
  - `linkedInURL` (`String`)
  - `gitHubURL` (`String`)
- **`DeveloperResponse`:** Includes all fields above plus server-controlled `id` (`Long`) and `createdAt` (`LocalDateTime`).
- **PUT vs PATCH:** `PUT` replaces all updatable fields (while preserving `id` and `createdAt`). `PATCH` only updates non-null fields; both omitted fields and explicit `null` values stay unchanged.

### Project DTOs
- **`CreateProjectRequest` / `UpdateProjectRequest` / `PatchProjectRequest`:**
  - `projectTitle` (`String`)
  - `description` (`String`)
  - `skills` (`List<String>`)
  - `ownerId` (`Long`)
  - `githubUrl` (`String`)
  - `members` (`List<Long>`)
- **`ProjectResponse`:** Includes all fields above plus server-controlled `projectId` (`Long`) and `createdAt` (`LocalDateTime`). Related developers are represented by IDs rather than nested entity objects.
- **PUT vs PATCH:** `PUT` replaces all updatable fields (while preserving `projectId` and `createdAt`). `PATCH` only updates non-null fields; both omitted fields and explicit `null` values stay unchanged.

## Checks Performed
- `./mvnw test` passed (`DevConnectApplicationTests` contextLoads).
- Verified `POST`, `GET` (by ID and list), `PUT`, and `PATCH` on both `/api/v1/developers` and `/api/v1/projects`.
- Verified `PATCH` leaves untouched fields unchanged.
- Verified matching and nonmatching skill searches (`/search?skill=...`).
- Verified `/api/v1/projects/developer/{developerId}` returns projects for both owner and member without duplicates, and returns `404` for an unknown developer ID.
- Verified unknown IDs (`404`) and duplicate email / phone / project title (`409`) cases.
- Stopped and restarted the Spring Boot server and confirmed updated developer and project records remained persisted in the H2 database.

## Request Checklist (API Review)
1. `POST /api/v1/developers` -> Create Developer 1 (`201`) and Developer 2 (`201`)
2. `POST /api/v1/developers` (duplicate email/phone) -> `409`
3. `GET /api/v1/developers` -> List developers (`200`)
4. `GET /api/v1/developers/1` -> Get developer (`200`)
5. `GET /api/v1/developers/99999` -> Unknown ID (`404`)
6. `PUT /api/v1/developers/1` -> Full update (`200`)
7. `PATCH /api/v1/developers/1` -> Partial update, verify untouched fields (`200`)
8. `GET /api/v1/developers/search?skill=java` -> Matching skill (`200`)
9. `GET /api/v1/developers/search?skill=rust` -> Nonmatching skill (`200`, `[]`)
10. `POST /api/v1/projects` -> Create project with `ownerId` and `members` (`201`)
11. `POST /api/v1/projects` (duplicate title) -> `409`; (unknown `ownerId`) -> `404`
12. `GET /api/v1/projects` and `GET /api/v1/projects/1` -> `200`; `GET /api/v1/projects/99999` -> `404`
13. `PUT /api/v1/projects/1` -> Full update (`200`)
14. `PATCH /api/v1/projects/1` -> Partial update, verify untouched fields (`200`)
15. `GET /api/v1/projects/search?skill=h2` -> Matching (`200`); `?skill=python` -> `[]`
16. `GET /api/v1/projects/developer/1` and `/developer/2` -> `200`; `/developer/99999` -> `404`
17. Restart server and re-run `GET /api/v1/developers/1` and `GET /api/v1/projects/1` -> Data persisted (`200`)

## Incomplete Work / Scope Notes
- Bean Validation annotations, global exception handling, authentication, and pagination were omitted as specified by the Lab 01 scope.
