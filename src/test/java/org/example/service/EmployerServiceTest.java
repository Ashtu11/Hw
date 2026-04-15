package org.example.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.dao.jpa.EmployerJpaRepository;
import org.example.model.Customer;
import org.example.model.Employer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployerServiceTest {

    @Mock
    private EmployerJpaRepository employerRepository;

    @Mock
    private CustomerJpaRepository customerRepository;

    private EmployerService employerService;

    @BeforeEach
    void setUp() {
        employerService = new EmployerService(employerRepository, customerRepository);
    }

    @Test
    void getAllReturnsEmployers() {
        List<Employer> employers = List.of(new Employer());
        when(employerRepository.findAll()).thenReturn(employers);
        assertEquals(employers, employerService.getAll());
    }

    @Test
    void getByIdReturnsEmployerWhenFound() {
        Employer employer = new Employer();
        when(employerRepository.findById(1L)).thenReturn(Optional.of(employer));
        assertEquals(employer, employerService.getById(1L));
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(employerRepository.findById(1L)).thenReturn(Optional.empty());
        assertNull(employerService.getById(1L));
    }

    @Test
    void createSavesEmployer() {
        Employer employer = new Employer();
        when(employerRepository.save(employer)).thenReturn(employer);
        assertEquals(employer, employerService.create(employer));
    }

    @Test
    void updateReturnsNullWhenMissing() {
        when(employerRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(employerService.update(2L, new Employer()));
    }

    @Test
    void updateChangesFieldsWhenFound() {
        Employer existing = new Employer();
        Employer updated = new Employer("New", "Address");
        when(employerRepository.findById(2L)).thenReturn(Optional.of(existing));
        when(employerRepository.save(existing)).thenReturn(existing);

        Employer result = employerService.update(2L, updated);

        assertEquals(existing, result);
        assertEquals("New", existing.getName());
        assertEquals("Address", existing.getAddress());
    }

    @Test
    void deleteReturnsFalseWhenMissing() {
        when(employerRepository.existsById(3L)).thenReturn(false);

        assertFalse(employerService.delete(3L));
        verify(employerRepository, never()).deleteById(any());
    }

    @Test
    void deleteReturnsTrueWhenDeleted() {
        when(employerRepository.existsById(3L)).thenReturn(true);

        assertTrue(employerService.delete(3L));
        verify(employerRepository).deleteById(3L);
    }

    @Test
    void addCustomerReturnsFalseWhenEmployerMissing() {
        when(employerRepository.findById(4L)).thenReturn(Optional.empty());
        when(customerRepository.findById(5L)).thenReturn(Optional.of(new Customer()));

        assertFalse(employerService.addCustomer(4L, 5L));
    }

    @Test
    void addCustomerReturnsTrueWhenAdded() {
        Employer employer = new Employer();
        employer.setId(4L);
        Customer customer = new Customer();
        customer.setId(5L);
        when(employerRepository.findById(4L)).thenReturn(Optional.of(employer));
        when(customerRepository.findById(5L)).thenReturn(Optional.of(customer));

        boolean result = employerService.addCustomer(4L, 5L);

        assertTrue(result);
        assertTrue(employer.getCustomers().contains(customer));
        assertTrue(customer.getEmployers().contains(employer));
    }

    @Test
    void removeCustomerReturnsFalseWhenMissingEntities() {
        when(employerRepository.findById(4L)).thenReturn(Optional.empty());
        when(customerRepository.findById(5L)).thenReturn(Optional.of(new Customer()));

        assertFalse(employerService.removeCustomer(4L, 5L));
    }

    @Test
    void removeCustomerReturnsTrueWhenRemovedFromBothSides() {
        Employer employer = new Employer();
        employer.setId(4L);
        Customer customer = new Customer();
        customer.setId(5L);
        employer.getCustomers().add(customer);
        customer.getEmployers().add(employer);
        when(employerRepository.findById(4L)).thenReturn(Optional.of(employer));
        when(customerRepository.findById(5L)).thenReturn(Optional.of(customer));

        boolean result = employerService.removeCustomer(4L, 5L);

        assertTrue(result);
        assertFalse(employer.getCustomers().contains(customer));
        assertFalse(customer.getEmployers().contains(employer));
    }
}
