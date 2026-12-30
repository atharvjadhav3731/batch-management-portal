# API Documentation — BatchManagementPortal

## Base URL

```text
http://localhost:8080
```

## Headers

For endpoints accepting JSON request bodies (`POST`, `PUT`):

```http
Content-Type: application/json
```

---

## Endpoints Summary

| Operation | HTTP Method | Endpoint | Success Status | Error Statuses |
| :--- | :--- | :--- | :--- | :--- |
| Health Check | `GET` | `/check` (alias: `/Check`) | `200 OK` | — |
| Add Batch | `POST` | `/batches` | `201 Created` | `400 Bad Request` |
| Display All Batches | `GET` | `/batches` | `200 OK` | `404 Not Found` |
| Search Batch by ID | `GET` | `/batches/id/{id}` | `200 OK` | `400 Bad Request`, `404 Not Found` |
| Update Batch by ID | `PUT` | `/batches/id/{id}` | `200 OK` | `400 Bad Request`, `404 Not Found` |
| Delete Batch by ID | `DELETE` | `/batches/id/{id}` | `204 No Content` | `400 Bad Request`, `404 Not Found` |

---

## Endpoint Details

### 1. Health Check

- **Method:** `GET`
- **URL:** `/check` (alias: `/Check`)
- **Sample Response (`200 OK`):**

```text
batch-management-portal is Live
```

### 2. Add Batch

- **Method:** `POST`
- **URL:** `/batches`
- **Validation Rules (`400 Bad Request`):** `name` must be non-blank; `fees` must be `>= 0`.

**Request JSON:**
```json
{
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

**Response (`201 Created`):**
```json
{
  "id": "6772b1c4e8a90f1234567890",
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

### 3. Display All Batches

- **Method:** `GET`
- **URL:** `/batches`
- Returns `404 Not Found` with empty body when the collection is empty.

**Response (`200 OK`):**
```json
[
  {
    "id": "6772b1c4e8a90f1234567890",
    "name": "Pre-Placement Activity",
    "fees": 21000
  },
  {
    "id": "6772b1d8e8a90f1234567891",
    "name": "Logic Building",
    "fees": 19000
  }
]
```

### 4. Search Batch by ID

- **Method:** `GET`
- **URL:** `/batches/id/{id}`
- **Path Parameter:** `id` — 24-character hexadecimal MongoDB `ObjectId`

**Response (`200 OK`):**
```json
{
  "id": "6772b1c4e8a90f1234567890",
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

**Malformed ObjectId (`400 Bad Request`):**
```json
{
  "error": "Invalid batch ID format. Expected a 24-character hexadecimal ObjectId."
}
```

### 5. Update Batch by ID

- **Method:** `PUT`
- **URL:** `/batches/id/{id}`

**Request JSON:**
```json
{
  "name": "Pre-Placement Activity Pro",
  "fees": 24000
}
```

**Response (`200 OK`):**
```json
{
  "id": "6772b1c4e8a90f1234567890",
  "name": "Pre-Placement Activity Pro",
  "fees": 24000
}
```

### 6. Delete Batch by ID

- **Method:** `DELETE`
- **URL:** `/batches/id/{id}`
- `204 No Content` when deleted, `404 Not Found` if missing, `400 Bad Request` for malformed `ObjectId`.
