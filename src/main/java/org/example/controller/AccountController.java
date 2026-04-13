package org.example.controller;

import org.example.dto.AmountRequest;
import org.example.dto.TransferRequest;
import org.example.model.Account;
import org.example.service.AccountService;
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
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody AmountRequest request) {
        Account account = accountService.deposit(request.getNumber(), request.getAmount());
        if (account == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request or account not found");
        }
        return ResponseEntity.ok(account);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody AmountRequest request) {
        Account account = accountService.withdraw(request.getNumber(), request.getAmount());
        if (account == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request, account not found, or insufficient funds");
        }
        return ResponseEntity.ok(account);
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody TransferRequest request) {
        boolean success = accountService.transfer(request.getFromNumber(), request.getToNumber(), request.getAmount());
        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request, accounts not found, or insufficient funds");
        }
        return ResponseEntity.ok("Transfer completed");
    }
}
