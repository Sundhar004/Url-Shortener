# URL Shortener

A Java-based desktop application that generates secure, shortened URLs with redirection functionality and MySQL database integration for efficient storage and retrieval.

---

## Tech Stack

- **Java** — Core application logic
- **JavaFX** — Desktop UI
- **MySQL** — Database for URL storage and mapping
- **JDBC** — Database connectivity
- **Maven** — Build and dependency management

---

## Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK) 17 or higher
- Maven 3.6 or higher
- MySQL Server 8.0 or higher

---

## Database Setup

1. Start your MySQL server
2. Create a new database:
   ```sql
   CREATE DATABASE url_shortener;
   ```
3. Create the URLs table:
   ```sql
   USE url_shortener;

   CREATE TABLE urls (
       id INT AUTO_INCREMENT PRIMARY KEY,
       original_url VARCHAR(2048) NOT NULL,
       short_code VARCHAR(20) NOT NULL UNIQUE,
       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );
   ```

---

## Configuration

Open the database configuration file in the project and update your MySQL credentials:

```java
String URL = "jdbc:mysql://localhost:3306/url_shortener";
String USER = "your_mysql_username";
String PASSWORD = "your_mysql_password";
```

---

## Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/Sundhar004/Url-Shortener.git
   cd Url-Shortener
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn javafx:run
   ```

---

## Features

- Shorten any long URL into a compact, unique code
- Redirect from short code back to the original URL
- MySQL-backed persistent storage
- Clean JavaFX desktop interface

---

## Project Structure

```
Url-Shortener/
├── src/
│   └── main/
│       ├── java/        # Java source files
│       └── resources/   # FXML and config files
├── pom.xml              # Maven configuration
└── README.md
```

---

## Author

**Sundhara Rameshwar S**
- GitHub: [@Sundhar004](https://github.com/Sundhar004)
- LinkedIn: [sundhara-rameshwar](https://www.linkedin.com/in/sundhara-rameshwar/)
