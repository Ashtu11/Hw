package org.example.dao;

import java.util.ArrayList;
import java.util.List;
import org.example.model.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDao implements Dao<Account> {
    private final List<Account> accounts = new ArrayList<>();
    private long idCounter = 1L;

    @Override
    public Account save(Account obj) {
        if (obj.getId() == null) {
            obj.setId(idCounter++);
            accounts.add(obj);
            return obj;
        }
        deleteById(obj.getId());
        accounts.add(obj);
        return obj;
    }

    @Override
    public boolean delete(Account obj) {
        return accounts.remove(obj);
    }

    @Override
    public void deleteAll(List<Account> entities) {
        accounts.removeAll(entities);
    }

    @Override
    public void saveAll(List<Account> entities) {
        entities.forEach(this::save);
    }

    @Override
    public List<Account> findAll() {
        return new ArrayList<>(accounts);
    }

    @Override
    public boolean deleteById(long id) {
        return accounts.removeIf(account -> account.getId() != null && account.getId() == id);
    }

    @Override
    public Account getOne(long id) {
        return accounts.stream()
                .filter(account -> account.getId() != null && account.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Account findByNumber(String number) {
        return accounts.stream()
                .filter(account -> account.getNumber().equals(number))
                .findFirst()
                .orElse(null);
    }
}
