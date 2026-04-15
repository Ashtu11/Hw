package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.AccountResponse;
import org.example.dto.AmountOperationRequest;
import org.example.dto.TransferOperationRequest;
import org.example.facade.AccountFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:3000")
public class AccountController {
    private final AccountFacade accountFacade;

    public AccountController(AccountFacade accountFacade) {
        this.accountFacade = accountFacade;
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@Valid @RequestBody AmountOperationRequest request) {
        AccountResponse account = accountFacade.deposit(request);
        if (account == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request or account not found");
        }
        return ResponseEntity.ok(account);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@Valid @RequestBody AmountOperationRequest request) {
        AccountResponse account = accountFacade.withdraw(request);
        if (account == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request, account not found, or insufficient funds");
        }
        return ResponseEntity.ok(account);
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@Valid @RequestBody TransferOperationRequest request) {
        boolean success = accountFacade.transfer(request);
        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request, accounts not found, or insufficient funds");
        }
        return ResponseEntity.ok("Transfer completed");
    }
}
