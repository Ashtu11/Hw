package org.example.service;

import org.example.dao.jpa.AccountJpaRepository;
import org.example.model.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final AccountJpaRepository accountRepository;
    private final AccountStateNotifier accountStateNotifier;

    public AccountService(AccountJpaRepository accountRepository, AccountStateNotifier accountStateNotifier) {
        this.accountRepository = accountRepository;
        this.accountStateNotifier = accountStateNotifier;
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
        Account saved = accountRepository.save(account);
        accountStateNotifier.notifyStateChanged(saved, "DEPOSIT");
        return saved;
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
        Account saved = accountRepository.save(account);
        accountStateNotifier.notifyStateChanged(saved, "WITHDRAW");
        return saved;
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
        Account savedFrom = accountRepository.save(from);
        Account savedTo = accountRepository.save(to);
        accountStateNotifier.notifyStateChanged(savedFrom, "TRANSFER_OUT");
        accountStateNotifier.notifyStateChanged(savedTo, "TRANSFER_IN");
        return true;
    }
}
