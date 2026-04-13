package org.example.controller;

import org.example.dto.CreateEmployerRequest;
import org.example.model.Employer;
import org.example.service.EmployerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employers")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployerController {
    private final EmployerService employerService;

    public EmployerController(EmployerService employerService) {
        this.employerService = employerService;
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployers() {
        return ResponseEntity.ok(employerService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployer(@PathVariable long id) {
        Employer employer = employerService.getById(id);
        if (employer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.ok(employer);
    }

    @PostMapping
    public ResponseEntity<?> createEmployer(@RequestBody CreateEmployerRequest request) {
        Employer employer = new Employer(request.getName(), request.getAddress());
        return ResponseEntity.status(HttpStatus.CREATED).body(employerService.create(employer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployer(@PathVariable long id, @RequestBody CreateEmployerRequest request) {
        Employer updated = employerService.update(id, new Employer(request.getName(), request.getAddress()));
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployer(@PathVariable long id) {
        if (!employerService.delete(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<?> addCustomerToEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        if (!employerService.addCustomer(employerId, customerId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer or customer not found");
        }
        return ResponseEntity.ok("Customer added to employer");
    }

    @DeleteMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<?> removeCustomerFromEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        if (!employerService.removeCustomer(employerId, customerId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer or customer relation not found");
        }
        return ResponseEntity.noContent().build();
    }
}
