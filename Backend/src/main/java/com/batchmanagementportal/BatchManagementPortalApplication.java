package com.batchmanagementportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * File Name        : BatchManagementPortalApplication.java
 * Description      : Main bootstrap class for the Batch Management Portal Spring Boot app.
 * Author           : Atharav Jadhav
 * Input            : Optional command-line arguments.
 * Expected Output  : Embedded web server running on the configured HTTP port (default 8080).
 * Algorithm        : Calls SpringApplication.run() to initialize auto-configuration and beans.
 * Time Complexity  : O(1) bootstrap delegation (excluding context bean wiring).
 * Space Complexity : O(1) local stack usage.
 * Assumptions      : MongoDB is running and accessible at the URI in application.properties.
 * Dependencies     : Spring Boot Starter WebMVC, Spring Data MongoDB.
 */
@SpringBootApplication
public class BatchManagementPortalApplication{

    public static void main(String[] args) {
        SpringApplication.run(BatchManagementPortalApplication.class, args);
    }
}
