package com.vistula.studentcrud;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API for students.
 * It uses the same StudentRepository as the Vaadin GUI (MainView),
 * so the API and the GUI work on the same data.
 */
@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    private final StudentRepository repository;

    // Spring injects the repository (constructor injection)
    public StudentRestController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET /api/students            -> all students
    // GET /api/students?name=John  -> students whose name contains "John"
    @GetMapping
    public List<Student> getAll(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return repository.findByNameContainingIgnoreCase(name.trim());
        }
        return repository.findAll();
    }

    // GET /api/students/{id} -> 200 OK or 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Student> student = repository.findById(id);

        if (student.isEmpty()) {
            return notFound(id);
        }
        return ResponseEntity.ok(student.get());
    }

    // POST /api/students -> 201 Created or 400 Bad Request
    @PostMapping
    public ResponseEntity<?> create(@RequestBody StudentRequest request) {
        String error = request.validate();
        if (error != null) {
            return ResponseEntity.badRequest().body(Map.of("error", error));
        }

        Student student = new Student(
                request.name().trim(),
                request.email().trim(),
                request.course().trim()
        );
        Student saved = repository.save(student);

        // Location header tells the client where the new resource is
        URI location = URI.create("/api/students/" + saved.getId());
        return ResponseEntity.created(location).body(saved);
    }

    // PUT /api/students/{id} -> 200 OK, 400 Bad Request or 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody StudentRequest request) {
        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) {
            return notFound(id);
        }

        String error = request.validate();
        if (error != null) {
            return ResponseEntity.badRequest().body(Map.of("error", error));
        }

        Student student = existing.get();
        student.setName(request.name().trim());
        student.setEmail(request.email().trim());
        student.setCourse(request.course().trim());

        return ResponseEntity.ok(repository.save(student));
    }

    // DELETE /api/students/{id} -> 204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return notFound(id);
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<?> notFound(Long id) {
        return ResponseEntity.status(404)
                .body(Map.of("error", "Student with id " + id + " not found"));
    }
}
