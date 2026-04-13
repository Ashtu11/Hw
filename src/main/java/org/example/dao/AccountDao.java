package org.example.dao;

import java.util.List;
import org.example.dao.jpa.AccountJpaRepository;
import org.example.model.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDao implements Dao<Account> {
    private final AccountJpaRepository repository;

    public AccountDao(AccountJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account save(Account obj) {
        return repository.save(obj);
    }

    @Override
    public boolean delete(Account obj) {
        if (obj == null || obj.getId() == null || !repository.existsById(obj.getId())) {
            return false;
        }
        repository.delete(obj);
        return true;
    }

    @Override
    public void deleteAll(List<Account> entities) {
        repository.deleteAll(entities);
    }

    @Override
    public void saveAll(List<Account> entities) {
        repository.saveAll(entities);
    }

    @Override
    public List<Account> findAll() {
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
    public Account getOne(long id) {
        return repository.findById(id).orElse(null);
    }

    public Account findByNumber(String number) {
        return repository.findByNumber(number).orElse(null);
    }
}
