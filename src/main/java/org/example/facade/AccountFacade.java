package org.example.facade;

import org.example.dto.AccountResponse;
import org.example.dto.AmountOperationRequest;
import org.example.dto.TransferOperationRequest;
import org.example.model.Account;
import org.example.service.AccountService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class AccountFacade {
    private final AccountService accountService;
    private final ModelMapper modelMapper;

    public AccountFacade(AccountService accountService, ModelMapper modelMapper) {
        this.accountService = accountService;
        this.modelMapper = modelMapper;
    }

    public AccountResponse deposit(AmountOperationRequest request) {
        Account account = accountService.deposit(request.getNumber(), request.getAmount());
        return account == null ? null : toAccountResponse(account);
    }

    public AccountResponse withdraw(AmountOperationRequest request) {
        Account account = accountService.withdraw(request.getNumber(), request.getAmount());
        return account == null ? null : toAccountResponse(account);
    }

    public boolean transfer(TransferOperationRequest request) {
        return accountService.transfer(request.getFromNumber(), request.getToNumber(), request.getAmount());
    }

    private AccountResponse toAccountResponse(Account account) {
        AccountResponse response = modelMapper.map(account, AccountResponse.class);
        response.setCustomerId(account.getCustomer() == null ? null : account.getCustomer().getId());
        return response;
    }
}
