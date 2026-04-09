# Fan-Powered Crowdsourcer (FundGigs)

Full-stack app where fans pledge money to help indie artists confirm gigs.

## Tech stack
- Backend: Spring Boot (Java 17), Maven
- Frontend: React (CRA)
- DB: MySQL (default) or in-memory H2 (optional)

## Run locally (Windows / PowerShell)

### 1) Backend (Spring Boot)

Option A — MySQL (recommended):

1. Start MySQL locally (default port `3306`).
2. Set environment variables (PowerShell):

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/fan_crowdsourcer?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "<your-mysql-password>"
```

3. Run backend:

```powershell
cd backend
mvn clean install
mvn spring-boot:run
```

Backend runs at `http://localhost:8080`.

Option B — H2 (no MySQL needed):

```powershell
cd backend
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=h2"
```

### 2) Frontend (React)

```powershell
cd frontend
npm install
npm start
```

Frontend runs at `http://localhost:3000`.

## Quick check

```powershell
curl http://localhost:8080/api/gigs
```

## API endpoints (backend)

- `GET /api/gigs`
- `GET /api/gigs/{id}`
- `POST /api/gigs`
- `DELETE /api/gigs/{id}`

- `GET /api/pledges/gig/{gigId}`
- `POST /api/pledges`
- `DELETE /api/pledges/{id}`
- `GET /api/pledges/density/overall`

- `GET /api/artists`
- `POST /api/artists`
- `GET /api/fans`
- `POST /api/fans`

## Notes

- MySQL credentials are NOT committed in the repo; configure via `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`.
- The frontend calls the backend on `http://localhost:8080`.
