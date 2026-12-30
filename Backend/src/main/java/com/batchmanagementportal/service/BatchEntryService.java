package com.batchmanagementportal.service;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * File Name        : BatchEntryService.java
 * Description      : Service layer managing batch business operations and repository calls.
 * Author           : Atharav Jadhav
 * Input            : BatchEntry records and ObjectId keys from the REST controller layer.
 * Expected Output  : Saved, fetched, checked, or deleted BatchEntry results.
 * Algorithm        : Delegates all database operations to the injected BatchEntryRepository.
 * Time Complexity  : O(1) for single-document operations; O(n) for retrieving all records.
 * Space Complexity : O(1) for single-document calls; O(n) for getAll() list output.
 * Assumptions      : Input validation is enforced by the controller prior to saving.
 * Dependencies     : Spring @Service, BatchEntryRepository, BatchEntry, BSON ObjectId.
 */
@Service
public class BatchEntryService {

    private final BatchEntryRepository batchEntryRepository;

    // Constructor injection improves immutability and simplifies Mockito unit testing
    public BatchEntryService(BatchEntryRepository batchEntryRepository) {
        this.batchEntryRepository = batchEntryRepository;
    }

    public BatchEntry saveEntry(BatchEntry batchEntry) {
        return batchEntryRepository.save(batchEntry);
    }

    public List<BatchEntry> getAll() {
        return batchEntryRepository.findAll();
    }

    public Optional<BatchEntry> findById(ObjectId id) {
        return batchEntryRepository.findById(id);
    }

    public boolean existsById(ObjectId id) {
        return batchEntryRepository.existsById(id);
    }

    public void deleteById(ObjectId id) {
        batchEntryRepository.deleteById(id);
    }
}
