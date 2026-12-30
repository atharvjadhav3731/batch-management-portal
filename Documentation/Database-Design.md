# Database Design — BatchManagementPortal

## Overview

`BatchManagementPortal` persists training batch records in **MongoDB** through **Spring Data MongoDB**.

- **Connection URI:** `mongodb://localhost:27017/batch-management-portal`
- **Database Name:** `batch-management-portal`
- **Collection Name:** `BatchDetails`

---

## Collection Schema: `BatchDetails`

| Field Name | MongoDB Type | Java Field Type | Constraints / Notes |
| :--- | :--- | :--- | :--- |
| `_id` | `ObjectId` | `org.bson.types.ObjectId` | Primary key (`@Id`). Generated automatically by MongoDB; serialized as a 24-char hex string (`id`) in JSON. |
| `name` | `String` | `java.lang.String` | Batch name (non-blank, trimmed on save/update). |
| `fees` | `Int32` | `int` | Batch fee amount (non-negative integer `>= 0`). |

---

## Sample MongoDB Document

```json
{
  "_id": {
    "$oid": "6772b1c4e8a90f1234567890"
  },
  "name": "Pre-Placement Activity",
  "fees": 21000,
  "_class": "com.batchmanagementportal.model.BatchEntry"
}
```

### Corresponding REST API JSON

```json
{
  "id": "6772b1c4e8a90f1234567890",
  "name": "Pre-Placement Activity",
  "fees": 21000
}
```

---

## Spring Data Mapping

- **Model Class:** `com.batchmanagementportal.model.BatchEntry`
  - `@Document(collection = "BatchDetails")`
  - `@Id` + `@JsonSerialize(using = ToStringSerializer.class)` on `ObjectId id`
- **Repository Interface:** `com.batchmanagementportal.repository.BatchEntryRepository`
  - Extends `MongoRepository<BatchEntry, ObjectId>` providing `save()`, `findAll()`, `findById()`, `existsById()`, and `deleteById()`.
