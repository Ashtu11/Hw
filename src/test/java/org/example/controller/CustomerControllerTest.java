package org.example.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;
import org.example.dto.AccountRequest;
import org.example.dto.AccountResponse;
import org.example.dto.CustomerRequest;
import org.example.dto.CustomerResponse;
import org.example.facade.CustomerFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

    @Mock
    private CustomerFacade customerFacade;

    private CustomerController controller;

    @BeforeEach
    void setUp() {
        controller = new CustomerController(customerFacade);
    }

    @Test
    void getAllCustomersReturnsPage() {
        Page<CustomerResponse> page = new PageImpl<>(List.of(new CustomerResponse()));
        when(customerFacade.getAll(0, 10)).thenReturn(page);

        ResponseEntity<Page<CustomerResponse>> result = controller.getAllCustomers(0, 10);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(page, result.getBody());
    }

    @Test
    void getCustomerReturnsNotFoundWhenMissing() {
        when(customerFacade.getById(1L)).thenReturn(null);

        ResponseEntity<?> result = controller.getCustomer(1L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Customer not found", result.getBody());
    }

    @Test
    void getCustomerReturnsCustomerWhenFound() {
        CustomerResponse response = new CustomerResponse();
        when(customerFacade.getById(1L)).thenReturn(response);

        ResponseEntity<?> result = controller.getCustomer(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void createCustomerReturnsCreated() {
        CustomerRequest request = new CustomerRequest();
        CustomerResponse response = new CustomerResponse();
        when(customerFacade.create(request)).thenReturn(response);

        ResponseEntity<CustomerResponse> result = controller.createCustomer(request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void updateCustomerReturnsNotFoundWhenMissing() {
        CustomerRequest request = new CustomerRequest();
        when(customerFacade.update(2L, request)).thenReturn(null);

        ResponseEntity<?> result = controller.updateCustomer(2L, request);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Customer not found", result.getBody());
    }

    @Test
    void updateCustomerReturnsOkWhenUpdated() {
        CustomerRequest request = new CustomerRequest();
        CustomerResponse response = new CustomerResponse();
        when(customerFacade.update(2L, request)).thenReturn(response);

        ResponseEntity<?> result = controller.updateCustomer(2L, request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void deleteCustomerReturnsNotFoundWhenMissing() {
        when(customerFacade.delete(3L)).thenReturn(false);

        ResponseEntity<?> result = controller.deleteCustomer(3L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Customer not found", result.getBody());
    }

    @Test
    void deleteCustomerReturnsNoContentWhenDeleted() {
        when(customerFacade.delete(3L)).thenReturn(true);

        ResponseEntity<?> result = controller.deleteCustomer(3L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
    }

    @Test
    void createAccountReturnsNotFoundWhenCustomerMissing() {
        AccountRequest request = new AccountRequest();
        when(customerFacade.createAccount(4L, request)).thenReturn(null);

        ResponseEntity<?> result = controller.createAccount(4L, request);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Customer not found", result.getBody());
    }

    @Test
    void createAccountReturnsCreatedWhenSuccess() {
        AccountRequest request = new AccountRequest();
        AccountResponse response = new AccountResponse();
        when(customerFacade.createAccount(4L, request)).thenReturn(response);

        ResponseEntity<?> result = controller.createAccount(4L, request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void deleteAccountReturnsNotFoundWhenMissing() {
        when(customerFacade.deleteAccount(5L, "n1")).thenReturn(false);

        ResponseEntity<?> result = controller.deleteAccount(5L, "n1");

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Account or customer not found", result.getBody());
    }

    @Test
    void deleteAccountReturnsNoContentWhenDeleted() {
        when(customerFacade.deleteAccount(5L, "n1")).thenReturn(true);

        ResponseEntity<?> result = controller.deleteAccount(5L, "n1");

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
    }
}
