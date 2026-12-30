package com.batchmanagementportal.controller;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * File Name        : BatchEntryController.java
 * Description      : REST controller providing CRUD endpoints under /batches.
 * Author           : Atharav Jadhav
 * Input            : HTTP GET/POST/PUT/DELETE requests with JSON payloads or ObjectId path params.
 * Expected Output  : JSON BatchEntry responses with HTTP codes 200, 201, 204, 400, or 404.
 * Algorithm        : Validates inputs, calls BatchEntryService, and maps results to ResponseEntity.
 * Time Complexity  : O(1) for single-record routes; O(n) for fetching all n batches.
 * Space Complexity : O(1) for single-record routes; O(n) for listing all batches.
 * Assumptions      : Batch names are non-blank, fees are non-negative, and IDs are 24-hex ObjectIds.
 * Dependencies     : Spring WebMVC, BatchEntryService, BatchEntry, BSON ObjectId.
 */
@RestController
@RequestMapping("/batches")
@CrossOrigin(origins = "*")
public class BatchEntryController {

    private final BatchEntryService batchEntryService;

    public BatchEntryController(BatchEntryService batchEntryService) {
        this.batchEntryService = batchEntryService;
    }

    @GetMapping
    public ResponseEntity<List<BatchEntry>> getAll() {
        List<BatchEntry> allData = batchEntryService.getAll();
        if (allData == null || allData.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(allData, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable ObjectId id) {
        Optional<BatchEntry> batchEntry = batchEntryService.findById(id);
        return batchEntry
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry batchEntry) {
        if (!isValidBatch(batchEntry)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        try {
            batchEntry.setName(batchEntry.getName().trim());
            BatchEntry savedEntry = batchEntryService.saveEntry(batchEntry);
            return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
        } catch (Exception ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<BatchEntry> updateEntryById(@PathVariable ObjectId id, @RequestBody BatchEntry batchEntry) {
        if (!isValidBatch(batchEntry)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        BatchEntry existing = batchEntryService.findById(id).orElse(null);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        existing.setName(batchEntry.getName().trim());
        existing.setFees(batchEntry.getFees());
        BatchEntry updated = batchEntryService.saveEntry(existing);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deleteEntryById(@PathVariable ObjectId id) {
        if (!batchEntryService.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        batchEntryService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Return a clear 400 error when an invalid ObjectId string is passed in the URL
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleInvalidObjectId(MethodArgumentTypeMismatchException ex) {
        return new ResponseEntity<>(
                Map.of("error", "Invalid batch ID format. Expected a 24-character hexadecimal ObjectId."),
                HttpStatus.BAD_REQUEST
        );
    }

    private boolean isValidBatch(BatchEntry batchEntry) {
        return batchEntry != null
                && batchEntry.getName() != null
                && !batchEntry.getName().trim().isEmpty()
                && batchEntry.getFees() >= 0;
    }
}
