package org.example.service;

import org.example.dao.jpa.AccountJpaRepository;
import org.example.model.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final AccountJpaRepository accountRepository;

    public AccountService(AccountJpaRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account deposit(String number, Double amount) {
        if (amount == null || amount <= 0) {
            return null;
        }
        Account account = accountRepository.findByNumber(number).orElse(null);
        if (account == null) {
            return null;
        }
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(String number, Double amount) {
        if (amount == null || amount <= 0) {
            return null;
        }
        Account account = accountRepository.findByNumber(number).orElse(null);
        if (account == null || account.getBalance() < amount) {
            return null;
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    @Transactional
    public boolean transfer(String fromNumber, String toNumber, Double amount) {
        if (amount == null || amount <= 0) {
            return false;
        }
        Account from = accountRepository.findByNumber(fromNumber).orElse(null);
        Account to = accountRepository.findByNumber(toNumber).orElse(null);
        if (from == null || to == null || from.getBalance() < amount) {
            return false;
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);
        return true;
    }
}
