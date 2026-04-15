package org.example.service;

import org.example.dao.jpa.AccountJpaRepository;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.model.Account;
import org.example.model.Currency;
import org.example.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerJpaRepository customerRepository;
    private final AccountJpaRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(
            CustomerJpaRepository customerRepository,
            AccountJpaRepository accountRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<Customer> getAll(int page, int size) {
        return customerRepository.findAll(PageRequest.of(page, size));
    }

    public Customer getById(long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public Customer create(Customer customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

    public Customer update(long id, Customer updatedCustomer) {
        Customer existing = customerRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(updatedCustomer.getName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setAge(updatedCustomer.getAge());
        existing.setPassword(passwordEncoder.encode(updatedCustomer.getPassword()));
        existing.setPhoneNumber(updatedCustomer.getPhoneNumber());
        return customerRepository.save(existing);
    }

    public boolean delete(long id) {
        if (!customerRepository.existsById(id)) {
            return false;
        }
        customerRepository.deleteById(id);
        return true;
    }

    public Account createAccount(long customerId, Currency currency, Double balance) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return null;
        }
        Account account = new Account(currency, customer);
        if (balance != null) {
            account.setBalance(balance);
        }
        customer.getAccounts().add(account);
        customerRepository.save(customer);
        return account;
    }

    public boolean deleteAccount(long customerId, String accountNumber) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null || !accountRepository.existsByNumberAndCustomerId(accountNumber, customerId)) {
            return false;
        }
        customer.getAccounts().removeIf(a -> a.getNumber().equals(accountNumber));
        accountRepository.deleteByNumberAndCustomerId(accountNumber, customerId);
        customerRepository.save(customer);
        return true;
    }
}
