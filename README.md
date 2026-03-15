# Luxe Rentals - House Rental

A simple Spring Boot web application for managing house rentals with user authentication, favorites, and admin management.

## ✅ Features
- User registration, login, and authentication
- Browse available houses
- View house details
- Add/remove favorites
- Admin dashboard for managing houses

## 🚀 Getting Started

### Prerequisites
- Java 17+ (or configured JDK for the project)
- Maven

### Run Locally

From the project root:

```bash
./mvnw spring-boot:run
```

Or build and run the jar:

```bash
./mvnw clean package
java -jar target/house-rental-0.0.1-SNAPSHOT.jar
```

The app should be available at: `http://localhost:8080`

## 📁 Project Structure

- `src/main/java` - Java source code
- `src/main/resources/templates` - Thymeleaf HTML templates
- `src/main/resources/static` - Static assets (CSS)

## 🛠 Configuration

Application settings are in `src/main/resources/application.properties`.

## 🧪 Notes
- Uploaded images are stored under the `uploads/` directory.

---

If you need help extending the app (e.g., adding search, pagination, or file upload improvements), just ask!