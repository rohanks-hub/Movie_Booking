## Movie Booking System (Spring Boot)

A simple movie ticket booking web application built with **Spring Boot**, **Spring Security**, **Thymeleaf**, and **MySQL**.  
Users can register, log in, browse available movies, and book tickets; admins can add new movies.

### Features

- **Authentication**
  - User registration with encrypted passwords (BCrypt).
  - Login via email + password using Spring Security.
  - Default users created on startup:
    - Admin: `admin@local` / `admin123`
    - User: `user@example.com` / `user123`
- **Movies**
  - List movies with genre, show time, total seats, and booked seats.
  - Admin can add new movies.
- **Booking**
  - Logged‑in users can book seats for a movie (until full).
  - Success / failure pages for bookings.

### Tech Stack

- Java, Spring Boot, Spring Web, Spring Security
- Spring Data JPA (Hibernate)
- MySQL
- Thymeleaf + HTML + CSS (no JS framework)

### Prerequisites

- Java 21+ (or your project’s configured JDK)
- Maven 3.x
- MySQL running locally (or adjust config)

### Database Configuration

Edit `src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/movie_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root@123
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.thymeleaf.cache=false
server.port=8080
```

Create the database once:

```sql
CREATE DATABASE movie_db;
```

### Running the Application

From the project root:

```bash
./mvnw spring-boot:run
```

Or with Maven installed:

```bash
mvn spring-boot:run
```

Then open in a browser:

- `http://localhost:8080/login` – Login page
- `http://localhost:8080/register` – Registration page

### Default Accounts

- **Admin**
  - Email: `admin@local`
  - Password: `admin123`
- **Normal User**
  - Email: `user@example.com`
  - Password: `user123`

These are created by `DataInitializer` on startup if they don’t already exist.

### How to Use

1. **Register** a new user at `/register` or log in using a default account.
2. After login, you’ll be redirected to the **Movie List**.
3. As a **user**:
   - See all movies.
   - Click **Book Ticket** on a movie that still has seats.
4. As an **admin** (`admin@local`):
   - Access the **Add Movie** page via **Add Movie** button.
   - Create new movies with title, genre, total seats, and show time.

### Main Packages / Files

- `com.ty.spring.MovieBookibgApplication` – main Spring Boot entry point.
- `SecurityConfig` – Spring Security configuration.
- `CustomUserDetailsService` – loads users from the database.
- `AppUser`, `UserRepository`, `UserService` – user model and persistence.
- `Movie`, `MovieRepository`, `MovieService`, `MovieController` – movie & booking logic.
- `src/main/resources/templates` – Thymeleaf HTML templates.
- `src/main/resources/static/css/styles.css` – global styling.

### Notes

- Passwords are stored using **BCrypt** (`PasswordEncoder` bean).
- JPA is configured with `spring.jpa.hibernate.ddl-auto=update`, so schema changes are applied automatically in development.
- For production, change this setting and secure database credentials.


