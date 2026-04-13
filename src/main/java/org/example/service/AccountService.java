package org.example.service;

import org.example.dao.AccountDao;
import org.example.model.Account;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountDao accountDao;

    public AccountService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public Account deposit(String number, Double amount) {
        if (amount == null || amount <= 0) {
            return null;
        }
        Account account = accountDao.findByNumber(number);
        if (account == null) {
            return null;
        }
        account.setBalance(account.getBalance() + amount);
        return accountDao.save(account);
    }

    public Account withdraw(String number, Double amount) {
        if (amount == null || amount <= 0) {
            return null;
        }
        Account account = accountDao.findByNumber(number);
        if (account == null || account.getBalance() < amount) {
            return null;
        }
        account.setBalance(account.getBalance() - amount);
        return accountDao.save(account);
    }

    public boolean transfer(String fromNumber, String toNumber, Double amount) {
        if (amount == null || amount <= 0) {
            return false;
        }
        Account from = accountDao.findByNumber(fromNumber);
        Account to = accountDao.findByNumber(toNumber);
        if (from == null || to == null || from.getBalance() < amount) {
            return false;
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountDao.save(from);
        accountDao.save(to);
        return true;
    }
}
