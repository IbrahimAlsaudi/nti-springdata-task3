package com.ialsaudi.spring_orm;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public class AccountDao {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(Account account) {
        entityManager.persist(account); // error -> rollback-only
    }

    @Transactional
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(Account.class, id)
        );
    }
    @Transactional
    public void deleteById(Long id) {
        Account account = entityManager.find(Account.class, id);
        if (account != null)
            entityManager.remove(account);
    }
    //modifies a managed entity. Dirty checking detects the change and synchronizes it at flush/commit
    @Transactional
    public void updateOwner(Long id, String newOwner) {
        Account account = entityManager.find(Account.class, id);
        if (account != null) {
            account.setOwner(newOwner);
        }
    }
    @Transactional
    public void flush() {
        entityManager.flush();
    }
}
