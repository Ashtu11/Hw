package org.example.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;
import org.example.dto.EmployerRequest;
import org.example.dto.EmployerResponse;
import org.example.facade.EmployerFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class EmployerControllerTest {

    @Mock
    private EmployerFacade employerFacade;

    private EmployerController controller;

    @BeforeEach
    void setUp() {
        controller = new EmployerController(employerFacade);
    }

    @Test
    void getAllEmployersReturnsList() {
        List<EmployerResponse> employers = List.of(new EmployerResponse());
        when(employerFacade.getAll()).thenReturn(employers);

        ResponseEntity<?> result = controller.getAllEmployers();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(employers, result.getBody());
    }

    @Test
    void getEmployerReturnsNotFoundWhenMissing() {
        when(employerFacade.getById(1L)).thenReturn(null);

        ResponseEntity<?> result = controller.getEmployer(1L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Employer not found", result.getBody());
    }

    @Test
    void getEmployerReturnsOkWhenFound() {
        EmployerResponse response = new EmployerResponse();
        when(employerFacade.getById(1L)).thenReturn(response);

        ResponseEntity<?> result = controller.getEmployer(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void createEmployerReturnsCreated() {
        EmployerRequest request = new EmployerRequest();
        EmployerResponse response = new EmployerResponse();
        when(employerFacade.create(request)).thenReturn(response);

        ResponseEntity<?> result = controller.createEmployer(request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void updateEmployerReturnsNotFoundWhenMissing() {
        EmployerRequest request = new EmployerRequest();
        when(employerFacade.update(2L, request)).thenReturn(null);

        ResponseEntity<?> result = controller.updateEmployer(2L, request);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Employer not found", result.getBody());
    }

    @Test
    void updateEmployerReturnsOkWhenUpdated() {
        EmployerRequest request = new EmployerRequest();
        EmployerResponse response = new EmployerResponse();
        when(employerFacade.update(2L, request)).thenReturn(response);

        ResponseEntity<?> result = controller.updateEmployer(2L, request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void deleteEmployerReturnsNotFoundWhenMissing() {
        when(employerFacade.delete(3L)).thenReturn(false);

        ResponseEntity<?> result = controller.deleteEmployer(3L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Employer not found", result.getBody());
    }

    @Test
    void deleteEmployerReturnsNoContentWhenDeleted() {
        when(employerFacade.delete(3L)).thenReturn(true);

        ResponseEntity<?> result = controller.deleteEmployer(3L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
    }

    @Test
    void addCustomerToEmployerReturnsNotFoundWhenMissing() {
        when(employerFacade.addCustomer(4L, 5L)).thenReturn(false);

        ResponseEntity<?> result = controller.addCustomerToEmployer(4L, 5L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Employer or customer not found", result.getBody());
    }

    @Test
    void addCustomerToEmployerReturnsOkWhenAdded() {
        when(employerFacade.addCustomer(4L, 5L)).thenReturn(true);

        ResponseEntity<?> result = controller.addCustomerToEmployer(4L, 5L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Customer added to employer", result.getBody());
    }

    @Test
    void removeCustomerFromEmployerReturnsNotFoundWhenMissing() {
        when(employerFacade.removeCustomer(4L, 5L)).thenReturn(false);

        ResponseEntity<?> result = controller.removeCustomerFromEmployer(4L, 5L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Employer or customer relation not found", result.getBody());
    }

    @Test
    void removeCustomerFromEmployerReturnsNoContentWhenRemoved() {
        when(employerFacade.removeCustomer(4L, 5L)).thenReturn(true);

        ResponseEntity<?> result = controller.removeCustomerFromEmployer(4L, 5L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
    }
}
