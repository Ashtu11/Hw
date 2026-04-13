package org.example.dao;

import java.util.List;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.model.Customer;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDao implements Dao<Customer> {
    private final CustomerJpaRepository repository;

    public CustomerDao(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer save(Customer obj) {
        return repository.save(obj);
    }

    @Override
    public boolean delete(Customer obj) {
        if (obj == null || obj.getId() == null || !repository.existsById(obj.getId())) {
            return false;
        }
        repository.delete(obj);
        return true;
    }

    @Override
    public void deleteAll(List<Customer> entities) {
        repository.deleteAll(entities);
    }

    @Override
    public void saveAll(List<Customer> entities) {
        repository.saveAll(entities);
    }

    @Override
    public List<Customer> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean deleteById(long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    @Override
    public Customer getOne(long id) {
        return repository.findById(id).orElse(null);
    }
}
