package org.example.service;

import java.util.List;
import org.example.dao.CustomerDao;
import org.example.dao.EmployerDao;
import org.example.model.Customer;
import org.example.model.Employer;
import org.springframework.stereotype.Service;

@Service
public class EmployerService {
    private final EmployerDao employerDao;
    private final CustomerDao customerDao;

    public EmployerService(EmployerDao employerDao, CustomerDao customerDao) {
        this.employerDao = employerDao;
        this.customerDao = customerDao;
    }

    public List<Employer> getAll() {
        return employerDao.findAll();
    }

    public Employer getById(long id) {
        return employerDao.getOne(id);
    }

    public Employer create(Employer employer) {
        return employerDao.save(employer);
    }

    public Employer update(long id, Employer updatedEmployer) {
        Employer existing = employerDao.getOne(id);
        if (existing == null) {
            return null;
        }
        existing.setName(updatedEmployer.getName());
        existing.setAddress(updatedEmployer.getAddress());
        return employerDao.save(existing);
    }

    public boolean delete(long id) {
        return employerDao.deleteById(id);
    }

    public boolean addCustomer(long employerId, long customerId) {
        Employer employer = employerDao.getOne(employerId);
        Customer customer = customerDao.getOne(customerId);
        if (employer == null || customer == null) {
            return false;
        }
        employer.getCustomers().add(customer);
        customer.getEmployers().add(employer);
        employerDao.save(employer);
        customerDao.save(customer);
        return true;
    }

    public boolean removeCustomer(long employerId, long customerId) {
        Employer employer = employerDao.getOne(employerId);
        Customer customer = customerDao.getOne(customerId);
        if (employer == null || customer == null) {
            return false;
        }
        boolean removedEmployerSide = employer.getCustomers().removeIf(c -> c.getId().equals(customerId));
        boolean removedCustomerSide = customer.getEmployers().removeIf(e -> e.getId().equals(employerId));
        employerDao.save(employer);
        customerDao.save(customer);
        return removedEmployerSide && removedCustomerSide;
    }
}
