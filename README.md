# Energy Dashboard API

REST API backend for the **Solargy Dashboard powered by Shell Global** — a solar energy admin dashboard.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.5**
- **Maven**

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+

### Run

```bash
cd energy-dashboard-api
./mvnw spring-boot:run
```

The server starts on **http://localhost:8080**.

### Build

```bash
./mvnw clean package
```

## API Endpoints

### Authentication

| Method | Path              | Body                          | Response                                    |
|--------|-------------------|-------------------------------|---------------------------------------------|
| POST   | `/api/auth/login` | `{ username, password }`      | `{ success, message, displayName }`         |

Default credentials: `admin` / `admin123`

### Users

| Method | Path                  | Params   | Response   |
|--------|-----------------------|----------|------------|
| GET    | `/api/users`          | —        | `User[]`   |
| GET    | `/api/users/search`   | `q`      | `User[]`   |

### Energy Data

| Method | Path                    | Params                          | Response         |
|--------|-------------------------|---------------------------------|------------------|
| GET    | `/api/energy/{userId}`  | `period` (week / month / year)  | `EnergyResponse` |

The response includes:
- `dataPoints[]` — daily generation & consumption values
- `totalGeneration`, `totalConsumption`, `exportToGrid`
- `minDailyGeneration`, `maxDailyGeneration`, `minDailyConsumption`, `maxDailyConsumption`
- `monthlyOverview` — current month totals (generation, consumption, export to grid)

### Admin

| Method | Path                    | Body                  | Response              |
|--------|-------------------------|-----------------------|-----------------------|
| GET    | `/api/admin/displayName`| —                     | `{ displayName }`     |
| PUT    | `/api/admin/displayName`| `{ displayName }`     | `{ displayName }`     |

### Settings

| Method | Path                      | Body              | Response            |
|--------|---------------------------|--------------------|---------------------|
| GET    | `/api/settings/threshold` | —                  | `{ threshold }`     |
| PUT    | `/api/settings/threshold` | `{ threshold }`    | `{ threshold }`     |

Default alert threshold: **500 kWh**.

## Data

All data is generated in-memory on startup (no database):

- **20 users** with names and emails
- **1 year** of daily energy data per user (generation 10–50 kWh, consumption 8–43 kWh)
- Fixed random seed (`42`) for reproducible data

## CORS

Configured to allow requests from `http://localhost:4200` (Angular dev server).

## Project Structure

```
src/main/java/com/energy/dashboard/
├── EnergyDashboardApiApplication.java
├── config/
│   └── CorsConfig.java
├── controller/
│   ├── AdminController.java
│   ├── AuthController.java
│   ├── EnergyController.java
│   ├── SettingsController.java
│   └── UserController.java
├── data/
│   └── DataProvider.java
└── model/
    ├── DisplayNameSetting.java
    ├── EnergyDataPoint.java
    ├── EnergyResponse.java
    ├── LoginRequest.java
    ├── LoginResponse.java
    ├── MonthlyOverview.java
    ├── ThresholdSetting.java
    └── User.java
```
