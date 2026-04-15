package org.example.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.example.dao.jpa.AccountJpaRepository;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.model.Account;
import org.example.model.Currency;
import org.example.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerJpaRepository customerRepository;

    @Mock
    private AccountJpaRepository accountRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService(customerRepository, accountRepository, passwordEncoder);
    }

    @Test
    void getAllReturnsPage() {
        Page<Customer> page = new PageImpl<>(List.of(new Customer()));
        when(customerRepository.findAll(any(org.springframework.data.domain.Pageable.class))).thenReturn(page);

        Page<Customer> result = customerService.getAll(0, 10);

        assertEquals(page, result);
    }

    @Test
    void getByIdReturnsEntityWhenFound() {
        Customer customer = new Customer();
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        assertEquals(customer, customerService.getById(1L));
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());
        assertNull(customerService.getById(1L));
    }

    @Test
    void createEncodesPasswordBeforeSave() {
        Customer customer = new Customer();
        customer.setPassword("raw");
        when(passwordEncoder.encode("raw")).thenReturn("encoded");
        when(customerRepository.save(customer)).thenReturn(customer);

        Customer result = customerService.create(customer);

        assertEquals("encoded", customer.getPassword());
        assertEquals(customer, result);
    }

    @Test
    void updateReturnsNullWhenCustomerMissing() {
        when(customerRepository.findById(2L)).thenReturn(Optional.empty());

        Customer result = customerService.update(2L, new Customer());

        assertNull(result);
    }

    @Test
    void updateUpdatesFieldsAndEncodesPassword() {
        Customer existing = new Customer();
        existing.setPassword("old");
        Customer updated = new Customer("Ann", "a@b.com", 20, "new-pass", "+380000000000");
        when(customerRepository.findById(2L)).thenReturn(Optional.of(existing));
        when(passwordEncoder.encode("new-pass")).thenReturn("encoded-pass");
        when(customerRepository.save(existing)).thenReturn(existing);

        Customer result = customerService.update(2L, updated);

        assertNotNull(result);
        assertEquals("Ann", existing.getName());
        assertEquals("encoded-pass", existing.getPassword());
    }

    @Test
    void deleteReturnsFalseWhenCustomerMissing() {
        when(customerRepository.existsById(3L)).thenReturn(false);

        assertFalse(customerService.delete(3L));
        verify(customerRepository, never()).deleteById(any());
    }

    @Test
    void deleteReturnsTrueWhenCustomerDeleted() {
        when(customerRepository.existsById(3L)).thenReturn(true);

        assertTrue(customerService.delete(3L));
        verify(customerRepository).deleteById(3L);
    }

    @Test
    void createAccountReturnsNullWhenCustomerMissing() {
        when(customerRepository.findById(4L)).thenReturn(Optional.empty());

        Account result = customerService.createAccount(4L, Currency.USD, 100.0);

        assertNull(result);
    }

    @Test
    void createAccountCreatesAndSavesAccount() {
        Customer customer = new Customer();
        when(customerRepository.findById(4L)).thenReturn(Optional.of(customer));

        Account result = customerService.createAccount(4L, Currency.EUR, 200.0);

        assertNotNull(result);
        assertEquals(200.0, result.getBalance());
        verify(customerRepository).save(customer);
    }

    @Test
    void deleteAccountReturnsFalseWhenCustomerOrAccountMissing() {
        when(customerRepository.findById(5L)).thenReturn(Optional.empty());

        assertFalse(customerService.deleteAccount(5L, "acc"));
    }

    @Test
    void deleteAccountReturnsTrueWhenDeleted() {
        Customer customer = new Customer();
        Account account = new Account();
        account.setNumber("acc");
        customer.getAccounts().add(account);
        when(customerRepository.findById(5L)).thenReturn(Optional.of(customer));
        when(accountRepository.existsByNumberAndCustomerId("acc", 5L)).thenReturn(true);

        boolean result = customerService.deleteAccount(5L, "acc");

        assertTrue(result);
        verify(accountRepository).deleteByNumberAndCustomerId("acc", 5L);
        verify(customerRepository).save(customer);
    }
}
