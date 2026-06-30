# LinkSwift | Premium URL Shortener Service

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

**LinkSwift** is a modern, high-performance URL shortener built with **Spring Boot 3** and backed by a **MySQL** database. It features an incredibly sleek, responsive, glassmorphic dark-themed user interface that allows users to instantly shorten URLs, copy them to their clipboard, and view real-time click analytics.

---

## ✨ Key Features

- **Instant URL Shortening**: High-performance URL encoding based on a Base62 mapping algorithm.
- **Real-Time Click Analytics**: Instantly tracks click counts, visitor IP addresses, timestamps, and user-agents/devices.
- **Glassmorphic Dark UI**: Modern dark-themed dashboard featuring soft blurred card backdrops, interactive hover effects, and ambient background glow.
- **Robust Persistence**: Backed by Hibernate ORM and MySQL with automatic schema updates.
- **Async Tracking**: Click tracking is offloaded asynchronously to ensure instant redirects and high throughput.

---

## 🎨 Visual Preview & Theme
LinkSwift prioritizes visual excellence and a premium layout:
- **Harmony & Contrast**: Deep slate backgrounds (`#0f172a`) mixed with rich linear gradients (`indigo`, `purple`, `pink`).
- **Glassmorphic Design**: Cards styled with soft borders (`rgba(255, 255, 255, 0.1)`) and backdrop blur (`16px`).
- **Outfit Typography**: Beautifully typeset with Google's modern *Outfit* font.

---

## 📂 System Architecture

The core architecture flows from the browser-based frontend through the controller and service layers into the persistence layer:

- **Frontend**: `index.html`
  - `POST /api/v1/shorten` → `UrlShortenerController`
  - `GET /api/v1/stats/{code}` → `UrlShortenerController`
- **Controller**: `UrlShortenerController`
  - orchestrates requests and delegates business logic to `UrlShorteningService`
- **Service**: `UrlShorteningService`
  - manages URL shortening and analytics workflows
- **Repositories**: `ShortUrlRepository`, `ClickEventRepository`
  - perform persistence operations for shortened URLs and click events
- **Database**: `MySQL` database `url_shortener_db`

---

## 🚀 Getting Started

### 📋 Prerequisites
- **Java JDK 17** or higher installed.
- **Apache Maven 3.8+** installed.
- **MySQL Database Server** running locally on port `3306`.

### ⚙️ Database Configuration
Before running, make sure your MySQL database server is running. Create a schema called `url_shortener_db` or let Spring Boot automatically create it.

Confirm your database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=Sundu@232004
```

### 💻 Running Locally

1. Clone this repository and navigate to the project directory:
   ```bash
   git clone https://github.com/Sundhar004/Url-Shortener.git
   cd Url-Shortener
   ```

2. Run the application using the Maven Spring Boot plugin:
   ```bash
   mvn spring-boot:run
   ```

3. Open your web browser and navigate to:
   👉 **[http://localhost:8080](http://localhost:8080)**

---

## 📡 REST API Reference

### 1. Shorten a URL
* **URL**: `/api/v1/shorten`
* **Method**: `POST`
* **Content-Type**: `application/json`
* **Request Body**:
  ```json
  {
    "originalUrl": "https://www.github.com/Sundhar004"
  }
  ```
* **Response Body**:
  ```json
  {
    "shortCode": "b",
    "shortUrl": "http://localhost:8080/b"
  }
  ```

### 2. Redirect to Original URL
* **URL**: `/{shortCode}`
* **Method**: `GET`
* **Description**: Automatically logs the click event (IP, timestamp, browser) and redirects the user to the destination URL.

### 3. Retrieve Click Analytics
* **URL**: `/api/v1/stats/{shortCode}`
* **Method**: `GET`
* **Response Body**:
  ```json
  [
    {
      "id": 1,
      "clickedAt": "2026-05-18T19:54:31Z",
      "ipAddress": "127.0.0.1",
      "userAgent": "Mozilla/5.0..."
    }
  ]
  ```

---

> [!TIP]
> **Performance Recommendation**: For highly scaled deployments, consider adding a Redis caching layer to resolve redirects even faster, minimizing database hits!

---

## 📄 License
This project is licensed under the MIT License - see the LICENSE file for details.
