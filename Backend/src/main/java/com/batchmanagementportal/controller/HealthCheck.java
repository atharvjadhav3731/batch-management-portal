package com.batchmanagementportal.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * File Name        : HealthCheck.java
 * Description      : Lightweight REST endpoint to confirm the portal server is online.
 * Author           : Atharav Jadhav
 * Input            : HTTP GET request to /check (or /Check).
 * Expected Output  : Plain text status message confirming server health.
 * Algorithm        : Returns a constant availability string.
 * Time Complexity  : O(1).
 * Space Complexity : O(1).
 * Assumptions      : Spring WebMVC dispatcher servlet is active.
 * Dependencies     : Spring WebMVC annotations.
 */
@RestController
@CrossOrigin(origins = "*")
public class HealthCheck {

    @GetMapping({"/check", "/Check"})
    public String check() {
        return "batch-management-portal is Live";
    }
}
