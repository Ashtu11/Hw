package org.example.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.EmployerRequest;
import org.example.dto.EmployerResponse;
import org.example.exception.ApiClientException;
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
@Slf4j
public class EmployerController {
    private final EmployerFacade employerFacade;

    public EmployerController(EmployerFacade employerFacade) {
        this.employerFacade = employerFacade;
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployers() {
        log.info("Get all employers request received");
        return ResponseEntity.ok(employerFacade.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerResponse> getEmployer(@PathVariable long id) {
        log.info("Get employer request received, id={}", id);
        EmployerResponse employer = employerFacade.getById(id);
        if (employer == null) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Employer not found");
        }
        return ResponseEntity.ok(employer);
    }

    @PostMapping
    public ResponseEntity<EmployerResponse> createEmployer(@Valid @RequestBody EmployerRequest request) {
        log.info("Create employer request received");
        return ResponseEntity.status(HttpStatus.CREATED).body(employerFacade.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerResponse> updateEmployer(@PathVariable long id, @Valid @RequestBody EmployerRequest request) {
        log.info("Update employer request received, id={}", id);
        EmployerResponse updated = employerFacade.update(id, request);
        if (updated == null) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Employer not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable long id) {
        log.info("Delete employer request received, id={}", id);
        if (!employerFacade.delete(id)) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Employer not found");
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<String> addCustomerToEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        log.info("Add customer to employer request received, employerId={}, customerId={}", employerId, customerId);
        if (!employerFacade.addCustomer(employerId, customerId)) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Employer or customer not found");
        }
        return ResponseEntity.ok("Customer added to employer");
    }

    @DeleteMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<Void> removeCustomerFromEmployer(@PathVariable long employerId, @PathVariable long customerId) {
        log.info("Remove customer from employer request received, employerId={}, customerId={}", employerId, customerId);
        if (!employerFacade.removeCustomer(employerId, customerId)) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Employer or customer relation not found");
        }
        return ResponseEntity.noContent().build();
    }
}
