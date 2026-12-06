package com.vistula.studentcrud;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Adds a few example students at startup.
 * H2 runs in memory, so the database is empty after every restart.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository repository;

    public DataLoader(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Student("John Smith", "john.smith@example.com", "Computer Engineering"));
            repository.save(new Student("Anna Kowalska", "anna.kowalska@example.com", "Cybersecurity"));
            repository.save(new Student("Johnny Walker", "johnny.walker@example.com", "Data Science"));
        }
    }
}
