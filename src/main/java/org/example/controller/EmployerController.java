package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.EmployerRequest;
import org.example.dto.EmployerResponse;
import org.example.facade.EmployerFacade;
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
    private final EmployerFacade employerFacade;

    public EmployerController(EmployerFacade employerFacade) {
        this.employerFacade = employerFacade;
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployers() {
        return ResponseEntity.ok(employerFacade.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployer(@PathVariable long id) {
        EmployerResponse employer = employerFacade.getById(id);
        if (employer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.ok(employer);
    }

    @PostMapping
    public ResponseEntity<?> createEmployer(@Valid @RequestBody EmployerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employerFacade.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployer(@PathVariable long id, @Valid @RequestBody EmployerRequest request) {
        EmployerResponse updated = employerFacade.update(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployer(@PathVariable long id) {
        if (!employerFacade.delete(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer not found");
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<?> addCustomerToEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        if (!employerFacade.addCustomer(employerId, customerId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer or customer not found");
        }
        return ResponseEntity.ok("Customer added to employer");
    }

    @DeleteMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<?> removeCustomerFromEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        if (!employerFacade.removeCustomer(employerId, customerId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employer or customer relation not found");
        }
        return ResponseEntity.noContent().build();
    }
}
