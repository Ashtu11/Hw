package org.example.dao;

import java.util.ArrayList;
import java.util.List;
import org.example.model.Customer;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDao implements Dao<Customer> {
    private final List<Customer> customers = new ArrayList<>();
    private long idCounter = 1L;

    @Override
    public Customer save(Customer obj) {
        if (obj.getId() == null) {
            obj.setId(idCounter++);
            customers.add(obj);
            return obj;
        }
        deleteById(obj.getId());
        customers.add(obj);
        return obj;
    }

    @Override
    public boolean delete(Customer obj) {
        return customers.remove(obj);
    }

    @Override
    public void deleteAll(List<Customer> entities) {
        customers.removeAll(entities);
    }

    @Override
    public void saveAll(List<Customer> entities) {
        entities.forEach(this::save);
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    @Override
    public boolean deleteById(long id) {
        return customers.removeIf(customer -> customer.getId() != null && customer.getId() == id);
    }

    @Override
    public Customer getOne(long id) {
        return customers.stream()
                .filter(customer -> customer.getId() != null && customer.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
