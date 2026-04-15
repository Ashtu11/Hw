package org.example.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.AccountRequest;
import org.example.dto.AccountResponse;
import org.example.dto.CustomerRequest;
import org.example.dto.CustomerResponse;
import org.example.exception.ApiClientException;
import org.example.facade.CustomerFacade;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:3000")
@Slf4j
public class CustomerController {
    private final CustomerFacade customerFacade;

    public CustomerController(CustomerFacade customerFacade) {
        this.customerFacade = customerFacade;
    }

    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Get all customers request received, page={}, size={}", page, size);
        return ResponseEntity.ok(customerFacade.getAll(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable long id) {
        log.info("Get customer request received, id={}", id);
        CustomerResponse customer = customerFacade.getById(id);
        if (customer == null) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        return ResponseEntity.ok(customer);
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest request) {
        log.info("Create customer request received");
        return ResponseEntity.status(HttpStatus.CREATED).body(customerFacade.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable long id, @Valid @RequestBody CustomerRequest request) {
        log.info("Update customer request received, id={}", id);
        CustomerResponse updated = customerFacade.update(id, request);
        if (updated == null) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable long id) {
        log.info("Delete customer request received, id={}", id);
        if (!customerFacade.delete(id)) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/accounts")
    public ResponseEntity<AccountResponse> createAccount(@PathVariable long id, @Valid @RequestBody AccountRequest request) {
        log.info("Create account request for customer id={}", id);
        AccountResponse account = customerFacade.createAccount(id, request);
        if (account == null) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @DeleteMapping("/{id}/accounts/{number}")
    public ResponseEntity<Void> deleteAccount(@PathVariable long id, @PathVariable String number) {
        log.info("Delete account request received, customer id={}, account number={}", id, number);
        if (!customerFacade.deleteAccount(id, number)) {
            throw new ApiClientException(HttpStatus.NOT_FOUND, "Account or customer not found");
        }
        return ResponseEntity.noContent().build();
    }
}
