# BatchManagementPortal

## 1. Project Overview

**BatchManagementPortal** is a full-stack web application built with **Spring Boot**, **MongoDB**, **HTML**, **CSS**, and **JavaScript**. It simplifies managing training batch records and fee structures through a clean web interface backed by a RESTful API and persistent NoSQL database.

---

## 2. Features

- **Add Batch:** Create a new batch with name and fee details (`POST /batches`).
- **Display Batches:** View all stored batches in a searchable table (`GET /batches`).
- **Search Batch by ID:** Retrieve a single batch by its MongoDB `ObjectId` (`GET /batches/id/{id}`).
- **Update Batch:** Modify an existing batch's name and fees (`PUT /batches/id/{id}`).
- **Delete Batch:** Remove an existing batch record (`DELETE /batches/id/{id}`).
- **Health Check:** Verify backend availability (`GET /check`).
- **Validation & Exception Handling:** Validates batch inputs and returns `400 Bad Request` / `404 Not Found` for invalid payloads, malformed `ObjectId`s, or missing records.

---

## 3. Technologies Used

- **Backend:** Java 21, Spring Boot 4.2.0, Spring WebMVC, Spring Data MongoDB, Lombok
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)
- **Database:** MongoDB (`batch-management-portal` database, `BatchDetails` collection)
- **Build Tool:** Apache Maven & Maven Wrapper (`mvnw` / `mvnw.cmd`)
- **Testing & Tools:** JUnit 5, Mockito, Spring MockMvc, Postman

---

## 4. System Architecture

![Application Architecture](Documentation/Architecture.png)

```text
User Interface (Browser)
        ↓
HTML, CSS and JavaScript (Frontend/)
        ↓
HTTP Request / REST API (JSON)
        ↓
Spring Boot Controller (BatchEntryController, HealthCheck)
        ↓
Service Layer (BatchEntryService)
        ↓
Repository Layer (BatchEntryRepository)
        ↓
MongoDB Database (batch-management-portal / BatchDetails)
```

For detailed contracts and schema design:
- [Documentation/API-Documentation.md](Documentation/API-Documentation.md)
- [Documentation/Database-Design.md](Documentation/Database-Design.md)

---

## 5. Project Structure

```text
batch-management-portal/
├── Backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/batchmanagementportal/
│   │   │   │   ├── BatchManagementPortalApplication.java
│   │   │   │   ├── controller/
│   │   │   │   │   ├── BatchEntryController.java
│   │   │   │   │   └── HealthCheck.java
│   │   │   │   ├── model/
│   │   │   │   │   └── BatchEntry.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── BatchEntryRepository.java
│   │   │   │   └── service/
│   │   │   │       └── BatchEntryService.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/java/com/batchmanagementportal/
│   │       ├── BatchManagementPortalApplicationTests.java
│   │       ├── controller/BatchEntryControllerTest.java
│   │       └── service/BatchEntryServiceTest.java
│   ├── .gitattributes
│   ├── .mvn/wrapper/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
├── Frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── Documentation/
│   ├── Architecture.png
│   ├── API-Documentation.md
│   └── Database-Design.md
├── Postman/
│   └── Portal.postman_collection.json
├── Screenshots/
│   ├── Add-Record.png
│   ├── Delete-Record.png
│   ├── Display-Records.png
│   ├── Home-Page.png
│   ├── README.md
│   └── Update-Record.png
├── .gitignore
└── README.md
```

---

## 6. Prerequisites

- **JDK:** 21 or later
- **Apache Maven:** 3.9+ (or use the included `Backend/mvnw` / `Backend/mvnw.cmd` wrapper)
- **MongoDB:** Local server running on `localhost:27017`
- **Web Browser:** Chrome, Edge, Firefox, or Safari
- **Postman (optional):** To import `Postman/Portal.postman_collection.json`

---

## 7. Installation

1. **Open the project folder:**
   ```bash
   cd batch-management-portal
   ```
2. **Start MongoDB** on `localhost:27017` (check `Backend/src/main/resources/application.properties`):
   ```properties
   spring.application.name=batch-management-portal
   spring.mongodb.uri=mongodb://localhost:27017/batch-management-portal
   ```
3. **Compile the backend:**
   ```bash
   cd Backend
   ./mvnw clean compile
   ```

---

## 8. Execution

1. **Start the Spring Boot backend:**
   ```bash
   cd Backend
   ./mvnw spring-boot:run
   ```
   *(Windows: `mvnw.cmd spring-boot:run`)*
2. **Open the portal:**
   - Integrated: `http://localhost:8080`
   - Standalone: Open `Frontend/index.html` in a browser or Live Server (CORS is enabled).
3. **Verify health check:**
   - `http://localhost:8080/check` → `batch-management-portal is Live`

---

## 9. Sample Input and Output

### Add Batch (`POST /batches`)

```json
{
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

Response (`201 Created`):
```json
{
  "id": "6772b1c4e8a90f1234567890",
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

### Display All Batches (`GET /batches`)

Response (`200 OK`):
```json
[
  {
    "id": "6772b1c4e8a90f1234567890",
    "name": "Pre-Placement Activity",
    "fees": 21000
  }
]
```

---

## 10. Screenshots

See [Screenshots/](Screenshots/README.md):

### Home Page
![Home Page](Screenshots/Home-Page.png)

### Add Record (`POST /batches`)
![Add Record](Screenshots/Add-Record.png)

### Display Records (`GET /batches`)
![Display Records](Screenshots/Display-Records.png)

### Update Record (`PUT /batches/id/{id}`)
![Update Record](Screenshots/Update-Record.png)

### Delete Record (`DELETE /batches/id/{id}`)
![Delete Record](Screenshots/Delete-Record.png)

---

## 11. Technical Concepts Implemented

- Spring Boot auto-configuration & layered architecture (`Controller -> Service -> Repository -> Model`)
- RESTful APIs with `GET`, `POST`, `PUT`, `DELETE` and `ResponseEntity`
- Dependency Injection & Inversion of Control (constructor injection)
- Spring Data MongoDB (`MongoRepository`) and `ObjectId` serialization (`ToStringSerializer`)
- Global controller exception handling (`@ExceptionHandler`)
- Vanilla JavaScript Fetch API (`async`/`await`) and dynamic DOM rendering
- Automated unit/WebMVC testing (JUnit 5, Mockito, MockMvc) & Postman testing

---

## 12. Testing

```bash
cd Backend
./mvnw test
```

- `BatchEntryControllerTest` — Tests `/check`, `/batches` CRUD routes, validation (`400`), missing records (`404`), and invalid `ObjectId` handling.
- `BatchEntryServiceTest` — Verifies repository delegation via Mockito.
- `BatchManagementPortalApplicationTests` — Smoke test for Spring context startup.

---

## 13. Challenges and Learnings

- Decoupled `Frontend/` and `Backend/` folders while keeping zero-config serving on `http://localhost:8080` via `spring.web.resources.static-locations`.
- Serialized MongoDB `ObjectId` values cleanly to 24-character hex strings using `ToStringSerializer` for easy reuse in search, update, and delete inputs.

---

## 14. Limitations

- No authentication or role-based access control.
- `GET /batches` returns all documents without server-side pagination.
- Requires a running local MongoDB server.

---

## 15. Future Enhancements

- Add Spring Security with JWT authentication.
- Add pagination, sorting, and search-by-name API endpoints.
- Add Jakarta Bean Validation annotations.
- Containerize backend and MongoDB with Docker Compose.

---

## 16. Author

- **Name:** Atharav Jadhav
- **GitHub:** [https://github.com/atharvjadhav3731](https://github.com/atharvjadhav3731)
- **LinkedIn:** *(Add your LinkedIn profile URL)*
- **Email:** *(Add your professional email address)*

---

## 17. Acknowledgements

- Spring Boot & Spring Data MongoDB Documentation
- Postman API Platform Documentation
- Full-stack repository organization guidelines
