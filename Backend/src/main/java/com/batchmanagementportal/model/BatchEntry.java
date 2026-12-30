package com.batchmanagementportal.model;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ser.std.ToStringSerializer;

/**
 * File Name        : BatchEntry.java
 * Description      : MongoDB document model representing a training batch in BatchDetails.
 * Author           : Atharav Jadhav
 * Input            : Batch name (String), fees (int), and optional MongoDB ObjectId.
 * Expected Output  : JSON payload containing a 24-character hex-string id, name, and fees.
 * Algorithm        : Maps fields to MongoDB document attributes via Spring Data and Lombok.
 * Time Complexity  : O(1) for getters and setters.
 * Space Complexity : O(1) per instance (excluding string buffer size).
 * Assumptions      : Fees are non-negative integers; MongoDB assigns id when not supplied.
 * Dependencies     : Spring Data MongoDB, BSON ObjectId, Jackson ToStringSerializer, Lombok.
 */
@Document(collection = "BatchDetails")
@Getter
@Setter
public class BatchEntry {

    @Id
    // Output ObjectId as a plain hex string so frontend forms and API clients can copy it directly
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId id;

    private String name;

    private int fees;
}
