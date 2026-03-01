# 🛒 Grocery Delivery App

Full-stack grocery delivery platform — **Android (Java)** + **Spring Boot API** + **Web Admin Panel**.

---

## 📁 Repository Structure

```
grocery-delivery/
├── android/                   # Android app — Java, MVVM, Room, Retrofit
│   └── app/src/main/
│       ├── java/com/grocery/
│       │   ├── ui/            # Activities, Fragments, Adapters, ViewModels
│       │   ├── data/          # Models, Room DB, Retrofit, Repositories
│       │   ├── domain/        # Use Cases (pure business logic)
│       │   ├── di/            # Hilt DI modules
│       │   └── service/       # FCM, Sync background services
│       └── res/               # Layouts XML, styles, drawables
├── backend/                   # Spring Boot REST API — Java, Maven
│   └── src/main/java/com/grocery/
│       ├── controller/        # REST endpoints
│       ├── service/           # Business logic
│       ├── repository/        # JPA repositories
│       ├── model/             # JPA entities
│       ├── dto/               # Request/Response DTOs
│       ├── security/          # JWT auth, filters
│       └── config/            # CORS, Swagger, App config
├── frontend/                  # Web admin panel — HTML5, CSS3, JS
│   ├── index.html
│   ├── pages/
│   ├── css/style.css
│   └── js/app.js
└── database/
    ├── schema.sql             # Full DDL
    └── seed.sql               # Sample data
```

---

## 🚀 Quick Start

### 1. Clone
```bash
git clone https://github.com/YOUR_USERNAME/grocery-delivery.git
cd grocery-delivery
```

### 2. Database
```bash
psql -U postgres -c "CREATE DATABASE grocery_db;"
psql -U postgres -d grocery_db -f database/schema.sql
psql -U postgres -d grocery_db -f database/seed.sql
```

### 3. Backend
```bash
cd backend
cp src/main/resources/application.properties.example src/main/resources/application.properties
# Edit with your DB credentials, JWT secret, Stripe key
mvn spring-boot:run
# → http://localhost:8080
# → Swagger UI: http://localhost:8080/swagger-ui.html
```

### 4. Android App
```bash
# Open android/ in Android Studio
# Add your google-services.json to android/app/
# Update BASE_URL in app/build.gradle if needed
# Run on emulator or device (API 26+)
```

### 5. Web Admin
```bash
# Open frontend/index.html in browser, or:
npx serve frontend/
```

---

## 🏗️ POM Architecture (Page Object Model — Modular)

```
┌──────────────────────────────────────────────────────┐
│  UI LAYER  (Android Activities / Fragments / XML)    │
├──────────────────────────────────────────────────────┤
│  DOMAIN LAYER  (Use Cases — pure Java, no Android)   │
├──────────────────────────────────────────────────────┤
│  DATA LAYER  (Repository → Room DB ↔ Retrofit API)   │
├───────────────────────┬──────────────────────────────┤
│  Spring Boot API      │  Web Admin (HTML/CSS/JS)      │
├───────────────────────┴──────────────────────────────┤
│  PostgreSQL Database                                 │
└──────────────────────────────────────────────────────┘
```

---

## 🌿 Git Branching Strategy
```
main         → production
develop      → integration
feature/*    → new features
fix/*        → bug fixes
release/*    → release candidates
```

---

## 🔧 Tech Stack

| Layer        | Technology                                 |
|--------------|--------------------------------------------|
| Android      | Java 17, MVVM, Room, Retrofit2, Hilt       |
| Backend      | Spring Boot 3.2, Spring Security, JPA      |
| Database     | PostgreSQL 15, Flyway migrations           |
| Auth         | JWT + OAuth2 (Google)                      |
| Payments     | Stripe Android SDK                         |
| Notifications| Firebase Cloud Messaging                   |
| Real-time    | WebSocket (STOMP)                          |
| Maps         | Google Maps SDK + Places API               |
| Admin UI     | HTML5, CSS3, Vanilla JS                    |

---

## 📄 License — MIT
