package com.ialsaudi.spring_orm;

import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;

@Service
public class AccountTransferService {
    private final AccountDao accountDao;
    private final TransactionTemplate transactionTemplate;

    public AccountTransferService(AccountDao accountDao, PlatformTransactionManager transactionManager) {
        this.accountDao = accountDao;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }
//    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        transactionTemplate.executeWithoutResult(transactionStatus -> {
            Account sender = accountDao.findById(fromId).orElseThrow();
            Account receiver = accountDao.findById(toId).orElseThrow();

            sender.setBalance(sender.getBalance().subtract(amount));
            receiver.setBalance(receiver.getBalance().add(amount));
        });
    }
}
