# TravelManager

TravelManager is a university SOA project with a Spring Boot REST API, an Angular standalone frontend, MySQL persistence, JWT authentication, reservation management, and an external REST Countries integration.

## Project structure

- `travelmanager/` — Spring Boot backend (Java 17, Maven)
- `frontend/` — Angular 21 frontend
- `schema table bd.txt` — database/schema notes included in the original project archive

## Requirements

- Java 17+
- Node.js 20.19+ (Node 22 recommended)
- npm
- MySQL 8+

## 1. Database

Create the database in MySQL:

```sql
CREATE DATABASE travelmanager_db;
```

The backend uses `spring.jpa.hibernate.ddl-auto=update`, so JPA creates/updates the tables when the application starts.

Default local database settings:
- URL: `jdbc:mysql://localhost:3306/travelmanager_db`
- Username: `root`
- Password: empty

If your MySQL settings differ, set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables, or edit `travelmanager/src/main/resources/application.properties`.

## 2. Start the backend

Open a terminal in `travelmanager/`:

Windows:
```powershell
.\mvnw.cmd spring-boot:run
```

macOS/Linux:
```bash
./mvnw spring-boot:run
```

Backend base URL: `http://localhost:8080/api`

Useful endpoints:
- `POST /api/clients` — register a client
- `POST /api/auth/login` — login and receive a JWT
- `GET /api/destinations` — public destinations
- `GET /api/voyages` — public voyages
- `GET /api/reservations` — authenticated user's reservations (or all reservations for ADMIN)
- `GET /api/external/countries/{country}` — external country information through the backend

## 3. Start the frontend

Open a second terminal in `frontend/`:

```bash
npm install
npm start
```

Open `http://localhost:4200`.

The API URL is configured in `frontend/src/environments/environement.ts`.

## 4. Create an administrator

Register a normal account through the website first. Then, in MySQL, promote that account:

```sql
UPDATE client
SET role = 'ADMIN'
WHERE email = 'your-admin-email@example.com';
```

Log out and log in again so the new role is included in the JWT. Admin pages and CRUD endpoints require this role.

## Implemented features

- Public home, destination catalogue, destination details, voyage catalogue and voyage details
- Client registration and JWT login
- Role-protected client and administrator dashboards
- Client reservation creation, reservation history and cancellation
- Reservation availability handling on the backend (places decrease on booking and are restored on cancellation)
- Administrator CRUD for destinations and voyages
- Administrator client and reservation overview
- External country facts displayed on destination details using the backend REST Countries integration
- Responsive layouts

## Notes

- The frontend expects the backend at `http://localhost:8080/api`.
- Keep the backend and frontend running in separate terminals.
- The external country information section needs a valid REST Countries API key. Configure it with `RESTCOUNTRIES_API_KEY` if the key in the local properties file is no longer valid.
- This archive excludes `.git`, `node_modules`, Angular cache, and Maven `target` folders. Run `npm install` before starting the frontend.
