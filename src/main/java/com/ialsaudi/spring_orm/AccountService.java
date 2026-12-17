package com.ialsaudi.spring_orm;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountDao accountDao;

    public AccountService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }


    @Transactional(propagation = Propagation.REQUIRED)
    public void openAccount(Account account) {
        accountDao.save(account);
        //rollback only
    }


    @Transactional(readOnly = true)
    public Account getAccount(Long id) {
        return accountDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found" + id));
    }

    @Transactional()
    public void deleteAccount(Long id) {
        accountDao.deleteById(id);
    }

    @Transactional
    public void updateOwner(Long id, String newOwner) {
        accountDao.updateOwner(id, newOwner);
    }
}
