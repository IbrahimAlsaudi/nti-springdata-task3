package com.ialsaudi.spring_orm;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try(var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            AccountService service =
                    context.getBean(AccountService.class);
            service.openAccount(new Account("Abdallah", new BigDecimal("5000.00"))); // DONE
//            System.out.println(service.getAccount(1L));

//            service.openAccount(new Account("Ibrahim", new BigDecimal("10000.00"))); //DONE

//            AccountTransferService transferService = context.getBean(AccountTransferService.class);
//            transferService.transfer(2L, 1L, new BigDecimal("1000.00"));
        }
    }
}
