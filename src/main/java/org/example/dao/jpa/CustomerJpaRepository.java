package org.example.dao.jpa;

import java.util.Optional;
import org.example.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerJpaRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
}
