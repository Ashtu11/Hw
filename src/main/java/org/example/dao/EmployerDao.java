package org.example.dao;

import java.util.List;
import org.example.dao.jpa.EmployerJpaRepository;
import org.example.model.Employer;
import org.springframework.stereotype.Repository;

@Repository
public class EmployerDao implements Dao<Employer> {
    private final EmployerJpaRepository repository;

    public EmployerDao(EmployerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employer save(Employer obj) {
        return repository.save(obj);
    }

    @Override
    public boolean delete(Employer obj) {
        if (obj == null || obj.getId() == null || !repository.existsById(obj.getId())) {
            return false;
        }
        repository.delete(obj);
        return true;
    }

    @Override
    public void deleteAll(List<Employer> entities) {
        repository.deleteAll(entities);
    }

    @Override
    public void saveAll(List<Employer> entities) {
        repository.saveAll(entities);
    }

    @Override
    public List<Employer> findAll() {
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
    public Employer getOne(long id) {
        return repository.findById(id).orElse(null);
    }
}
