package org.example.service;

import java.util.List;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.dao.jpa.EmployerJpaRepository;
import org.example.model.Customer;
import org.example.model.Employer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployerService {
    private final EmployerJpaRepository employerRepository;
    private final CustomerJpaRepository customerRepository;

    public EmployerService(EmployerJpaRepository employerRepository, CustomerJpaRepository customerRepository) {
        this.employerRepository = employerRepository;
        this.customerRepository = customerRepository;
    }

    public List<Employer> getAll() {
        return employerRepository.findAll();
    }

    public Employer getById(long id) {
        return employerRepository.findById(id).orElse(null);
    }

    public Employer create(Employer employer) {
        return employerRepository.save(employer);
    }

    public Employer update(long id, Employer updatedEmployer) {
        Employer existing = employerRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(updatedEmployer.getName());
        existing.setAddress(updatedEmployer.getAddress());
        return employerRepository.save(existing);
    }

    public boolean delete(long id) {
        if (!employerRepository.existsById(id)) {
            return false;
        }
        employerRepository.deleteById(id);
        return true;
    }

    @Transactional
    public boolean addCustomer(long employerId, long customerId) {
        Employer employer = employerRepository.findById(employerId).orElse(null);
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (employer == null || customer == null) {
            return false;
        }
        employer.getCustomers().add(customer);
        customer.getEmployers().add(employer);
        employerRepository.save(employer);
        customerRepository.save(customer);
        return true;
    }

    @Transactional
    public boolean removeCustomer(long employerId, long customerId) {
        Employer employer = employerRepository.findById(employerId).orElse(null);
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (employer == null || customer == null) {
            return false;
        }
        boolean removedEmployerSide = employer.getCustomers().removeIf(c -> c.getId().equals(customerId));
        boolean removedCustomerSide = customer.getEmployers().removeIf(e -> e.getId().equals(employerId));
        employerRepository.save(employer);
        customerRepository.save(customer);
        return removedEmployerSide && removedCustomerSide;
    }
}
