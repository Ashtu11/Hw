package org.example.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.AccountResponse;
import org.example.dto.AmountOperationRequest;
import org.example.dto.TransferOperationRequest;
import org.example.exception.ApiClientException;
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
@Slf4j
public class AccountController {
    private final AccountFacade accountFacade;

    public AccountController(AccountFacade accountFacade) {
        this.accountFacade = accountFacade;
    }

    @PostMapping("/deposit")
    public ResponseEntity<AccountResponse> deposit(@Valid @RequestBody AmountOperationRequest request) {
        log.info("Deposit request received for account {}", request.getNumber());
        AccountResponse account = accountFacade.deposit(request);
        if (account == null) {
            throw new ApiClientException(HttpStatus.BAD_REQUEST, "Invalid request or account not found");
        }
        log.info("Deposit completed for account {}", request.getNumber());
        return ResponseEntity.ok(account);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<AccountResponse> withdraw(@Valid @RequestBody AmountOperationRequest request) {
        log.info("Withdraw request received for account {}", request.getNumber());
        AccountResponse account = accountFacade.withdraw(request);
        if (account == null) {
            throw new ApiClientException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid request, account not found, or insufficient funds"
            );
        }
        log.info("Withdraw completed for account {}", request.getNumber());
        return ResponseEntity.ok(account);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@Valid @RequestBody TransferOperationRequest request) {
        log.info("Transfer request received from account {} to account {}", request.getFromNumber(), request.getToNumber());
        boolean success = accountFacade.transfer(request);
        if (!success) {
            throw new ApiClientException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid request, accounts not found, or insufficient funds"
            );
        }
        log.info("Transfer completed from account {} to account {}", request.getFromNumber(), request.getToNumber());
        return ResponseEntity.ok("Transfer completed");
    }
}
