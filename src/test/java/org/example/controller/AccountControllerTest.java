package org.example.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.when;

import org.example.dto.AccountResponse;
import org.example.dto.AmountOperationRequest;
import org.example.dto.TransferOperationRequest;
import org.example.facade.AccountFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @Mock
    private AccountFacade accountFacade;

    private AccountController controller;

    @BeforeEach
    void setUp() {
        controller = new AccountController(accountFacade);
    }

    @Test
    void depositReturnsOkWhenOperationSuccessful() {
        AmountOperationRequest request = new AmountOperationRequest();
        request.setNumber("acc-1");
        request.setAmount(100.0);
        AccountResponse response = new AccountResponse();
        when(accountFacade.deposit(request)).thenReturn(response);

        ResponseEntity<?> result = controller.deposit(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void depositReturnsBadRequestWhenOperationFailed() {
        AmountOperationRequest request = new AmountOperationRequest();
        when(accountFacade.deposit(request)).thenReturn(null);

        ResponseEntity<?> result = controller.deposit(request);

        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertEquals("Invalid request or account not found", result.getBody());
    }

    @Test
    void withdrawReturnsOkWhenOperationSuccessful() {
        AmountOperationRequest request = new AmountOperationRequest();
        AccountResponse response = new AccountResponse();
        when(accountFacade.withdraw(request)).thenReturn(response);

        ResponseEntity<?> result = controller.withdraw(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void withdrawReturnsBadRequestWhenOperationFailed() {
        AmountOperationRequest request = new AmountOperationRequest();
        when(accountFacade.withdraw(request)).thenReturn(null);

        ResponseEntity<?> result = controller.withdraw(request);

        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertEquals("Invalid request, account not found, or insufficient funds", result.getBody());
    }

    @Test
    void transferReturnsOkWhenOperationSuccessful() {
        TransferOperationRequest request = new TransferOperationRequest();
        when(accountFacade.transfer(request)).thenReturn(true);

        ResponseEntity<?> result = controller.transfer(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Transfer completed", result.getBody());
    }

    @Test
    void transferReturnsBadRequestWhenOperationFailed() {
        TransferOperationRequest request = new TransferOperationRequest();
        when(accountFacade.transfer(request)).thenReturn(false);

        ResponseEntity<?> result = controller.transfer(request);

        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertInstanceOf(String.class, result.getBody());
    }
}
