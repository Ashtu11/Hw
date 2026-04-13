package org.example.service;

import java.util.List;
import org.example.dao.AccountDao;
import org.example.dao.CustomerDao;
import org.example.model.Account;
import org.example.model.Currency;
import org.example.model.Customer;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerDao customerDao;
    private final AccountDao accountDao;

    public CustomerService(CustomerDao customerDao, AccountDao accountDao) {
        this.customerDao = customerDao;
        this.accountDao = accountDao;
    }

    public List<Customer> getAll() {
        return customerDao.findAll();
    }

    public Customer getById(long id) {
        return customerDao.getOne(id);
    }

    public Customer create(Customer customer) {
        return customerDao.save(customer);
    }

    public Customer update(long id, Customer updatedCustomer) {
        Customer existing = customerDao.getOne(id);
        if (existing == null) {
            return null;
        }
        existing.setName(updatedCustomer.getName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setAge(updatedCustomer.getAge());
        return customerDao.save(existing);
    }

    public boolean delete(long id) {
        Customer customer = customerDao.getOne(id);
        if (customer == null) {
            return false;
        }
        return customerDao.deleteById(id);
    }

    public Account createAccount(long customerId, Currency currency) {
        Customer customer = customerDao.getOne(customerId);
        if (customer == null) {
            return null;
        }
        Account account = new Account(currency, customer);
        accountDao.save(account);
        customer.getAccounts().add(account);
        customerDao.save(customer);
        return account;
    }

    public boolean deleteAccount(long customerId, String accountNumber) {
        Customer customer = customerDao.getOne(customerId);
        if (customer == null) {
            return false;
        }
        Account account = accountDao.findByNumber(accountNumber);
        if (account == null || account.getCustomer() == null || !account.getCustomer().getId().equals(customerId)) {
            return false;
        }
        boolean removedFromCustomer = customer.getAccounts().removeIf(a -> a.getNumber().equals(accountNumber));
        boolean removedFromDao = accountDao.delete(account);
        customerDao.save(customer);
        return removedFromCustomer && removedFromDao;
    }
}
