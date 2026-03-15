# Luxe Rentals – Online House Rental (Spring Boot)

> A lightweight Spring Boot web application for browsing, favoriting, and managing rental listings with an admin dashboard and image uploads.

---

## 🚀 What this project does

**Luxe Rentals** is a simple **house rental marketplace** built with **Spring Boot + Thymeleaf**. It supports:

- **User authentication** (login/register)
- **Search + filters** (keyword, location, price range, bedrooms)
- **Favorite listings** (user-specific favorites)
- **House details page** with multiple images
- **Admin dashboard** to add / edit / delete listings
- **Image uploads** stored in a local `uploads/` directory

---

## ✅ Why it’s useful

- Great starter template for building a real estate rental portal
- Demonstrates typical web app patterns: MVC, JPA, file uploads, session-based auth
- Easily extendable: integrate real payment flows, external storage (S3), full security (Spring Security), REST API, etc.

---

## 🧰 Getting started (Developer setup)

### Prerequisites

- Java 17 (LTS)
- Maven 3.8+
- MySQL (or another JDBC-compatible database)

### Clone & Build

```bash
git clone <repo-url>
cd Luxe-Rentals-House-Rental
mvn clean package
```

### Configure database

By default, the app expects a local MySQL database at `localhost:3306` and will create the schema if it does not exist.

Update `src/main/resources/application.properties` as needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/houserental_db?createDatabaseIfNotExist=true&useSSL=false
spring.datasource.username=root
spring.datasource.password=your_db_password
```

> ⚠️ The project currently stores passwords as plain text. For production use, replace this with a secure hashing strategy (e.g., BCrypt) and add proper authentication/authorization (Spring Security).

### Run the app

```bash
mvn spring-boot:run
```

Then open:  `http://localhost:8080`

---

## 🧑‍💼 Default accounts

A default admin user is seeded automatically on first startup:

- **Email:** `admin@luxerentals.com`
- **Password:** `admin123`

Use this account to access the admin dashboard at: `http://localhost:8080/admin`

---

## 🧭 Key features

### ✅ For regular users

- Browse all rental listings
- Search + filter by location, price range, bedrooms, keyword
- View detailed listing pages
- Save favorites (⭐) and view favorites listing

### ✅ For admins (role = `ADMIN`)

- Add new listings with main image + additional images
- Edit listing details (including updating images)
- Delete listings

---

## 📁 Project structure

```
src/main/java/com/rental/houserental
├── config/      (Spring MVC + data seeder)
├── controller/  (web controllers)
├── entity/      (JPA entities)
├── repository/  (Spring Data JPA)
└── service/     (business logic)

src/main/resources
├── templates/    (Thymeleaf views)
└── static/       (CSS, uploads exposed via /uploads/**)
```

---

## 🛠️ Customization & extension ideas

- Add **Spring Security** for role-based access control and password hashing
- Replace local file uploads with cloud storage (S3, Azure Blob)
- Add REST APIs for mobile/SPA clients
- Add pagination for listings
- Add user profiles, messaging, booking workflows

---

## 🆘 Where to get help

- Check the code comments in `src/main/java/...` for implementation details
- Ask questions or open issues in the repository

---

## 🤝 Contributing

If you want to contribute, please create a PR and follow the repository's contribution guidelines.

> Tip: Add a `CONTRIBUTING.md` file and link it here (e.g., `docs/CONTRIBUTING.md`).

---

## 📄 License

See the [LICENSE](LICENSE) file.
