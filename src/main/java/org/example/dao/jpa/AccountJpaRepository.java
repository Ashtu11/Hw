package org.example.dao.jpa;

import java.util.Optional;
import org.example.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJpaRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByNumber(String number);

    boolean existsByNumberAndCustomerId(String number, Long customerId);

    void deleteByNumberAndCustomerId(String number, Long customerId);
}
