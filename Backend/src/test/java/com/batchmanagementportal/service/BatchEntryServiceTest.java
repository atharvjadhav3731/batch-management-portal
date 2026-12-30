package com.batchmanagementportal.service;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * File Name        : BatchEntryServiceTest.java
 * Description      : Unit tests confirming BatchEntryService delegates CRUD calls to the repository.
 * Author           : Atharav Jadhav
 * Input            : Mocked BatchEntryRepository behavior and sample BatchEntry objects.
 * Expected Output  : Matching return values and verified repository interactions.
 * Algorithm        : Uses Mockito to isolate service methods from MongoDB.
 * Time Complexity  : O(1) per test method.
 * Space Complexity : O(1).
 * Assumptions      : MongoRepository handles database query execution in production.
 * Dependencies     : JUnit 5, Mockito.
 */
@ExtendWith(MockitoExtension.class)
class BatchEntryServiceTest {

    @Mock
    private BatchEntryRepository batchEntryRepository;

    @InjectMocks
    private BatchEntryService batchEntryService;

    @Test
    void saveEntryDelegatesToRepository() {
        BatchEntry entry = new BatchEntry();
        entry.setName("Java Full Stack");
        entry.setFees(28000);
        when(batchEntryRepository.save(entry)).thenReturn(entry);

        BatchEntry result = batchEntryService.saveEntry(entry);

        assertEquals("Java Full Stack", result.getName());
        assertEquals(28000, result.getFees());
        verify(batchEntryRepository).save(entry);
    }

    @Test
    void getAllReturnsRepositoryList() {
        BatchEntry entry = new BatchEntry();
        entry.setName("Data Structures");
        when(batchEntryRepository.findAll()).thenReturn(List.of(entry));

        List<BatchEntry> results = batchEntryService.getAll();

        assertEquals(1, results.size());
        assertEquals("Data Structures", results.get(0).getName());
    }

    @Test
    void findByIdReturnsOptionalFromRepository() {
        ObjectId id = new ObjectId();
        BatchEntry entry = new BatchEntry();
        entry.setId(id);
        when(batchEntryRepository.findById(id)).thenReturn(Optional.of(entry));

        Optional<BatchEntry> found = batchEntryService.findById(id);

        assertTrue(found.isPresent());
        assertEquals(id, found.get().getId());
    }

    @Test
    void deleteByIdDelegatesToRepository() {
        ObjectId id = new ObjectId();

        batchEntryService.deleteById(id);

        verify(batchEntryRepository).deleteById(id);
    }
}
