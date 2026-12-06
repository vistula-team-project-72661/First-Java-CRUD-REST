package com.vistula.studentcrud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/students/statistics
 * Implemented by student 71604 (team collaboration).
 */
@RestController
public class StatisticsController {

    public record Statistics(long totalCustomers, String contributorStudentId) {
    }

    private final StudentRepository repository;

    public StatisticsController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/students/statistics")
    public Statistics statistics() {
        
        return new Statistics(repository.count(), "71604");
    }
}
