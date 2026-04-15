package org.example.facade;

import java.util.Set;
import java.util.stream.Collectors;
import org.example.dto.AccountRequest;
import org.example.dto.AccountResponse;
import org.example.dto.CustomerRequest;
import org.example.dto.CustomerResponse;
import org.example.dto.EmployerShortResponse;
import org.example.model.Account;
import org.example.model.Customer;
import org.example.service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class CustomerFacade {
    private final CustomerService customerService;
    private final ModelMapper modelMapper;

    public CustomerFacade(CustomerService customerService, ModelMapper modelMapper) {
        this.customerService = customerService;
        this.modelMapper = modelMapper;
    }

    public Page<CustomerResponse> getAll(int page, int size) {
        return customerService.getAll(page, size).map(this::toCustomerResponse);
    }

    public CustomerResponse getById(long id) {
        Customer customer = customerService.getById(id);
        return customer == null ? null : toCustomerResponse(customer);
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = modelMapper.map(request, Customer.class);
        return toCustomerResponse(customerService.create(customer));
    }

    public CustomerResponse update(long id, CustomerRequest request) {
        Customer customer = modelMapper.map(request, Customer.class);
        Customer updated = customerService.update(id, customer);
        return updated == null ? null : toCustomerResponse(updated);
    }

    public boolean delete(long id) {
        return customerService.delete(id);
    }

    public AccountResponse createAccount(long customerId, AccountRequest request) {
        Account account = customerService.createAccount(customerId, request.getCurrency(), request.getBalance());
        return account == null ? null : toAccountResponse(account);
    }

    public boolean deleteAccount(long customerId, String accountNumber) {
        return customerService.deleteAccount(customerId, accountNumber);
    }

    private CustomerResponse toCustomerResponse(Customer customer) {
        CustomerResponse response = modelMapper.map(customer, CustomerResponse.class);
        response.setAccounts(customer.getAccounts().stream().map(this::toAccountResponse).toList());
        Set<EmployerShortResponse> employers = customer.getEmployers().stream()
                .map(employer -> modelMapper.map(employer, EmployerShortResponse.class))
                .collect(Collectors.toSet());
        response.setEmployers(employers);
        return response;
    }

    private AccountResponse toAccountResponse(Account account) {
        AccountResponse response = modelMapper.map(account, AccountResponse.class);
        response.setCustomerId(account.getCustomer() == null ? null : account.getCustomer().getId());
        return response;
    }
}
