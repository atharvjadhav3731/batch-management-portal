package com.batchmanagementportal.repository;

import com.batchmanagementportal.model.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * File Name        : BatchEntryRepository.java
 * Description      : Repository interface for CRUD persistence on BatchEntry documents.
 * Author           : Atharav Jadhav
 * Input            : BatchEntry entities and ObjectId keys.
 * Expected Output  : Stored, queried, or deleted documents in the BatchDetails collection.
 * Algorithm        : Uses Spring Data MongoRepository auto-generated proxy methods.
 * Time Complexity  : O(1) indexed _id operations; O(n) for full collection queries.
 * Space Complexity : O(n) when returning all n documents.
 * Assumptions      : MongoDB connection is active and writable.
 * Dependencies     : Spring Data MongoDB, BatchEntry model, BSON ObjectId.
 */
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId> {
}
