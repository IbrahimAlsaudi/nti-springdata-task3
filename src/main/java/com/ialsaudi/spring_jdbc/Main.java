package com.ialsaudi.spring_jdbc;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);

        UserDao dao = context.getBean(UserDao.class);
        System.out.println(dao);

        User user = new User(6L, "Sayed", "Sayed@email.com");

//        dao.save(user); //DONE
//        dao.deleteById(user.getId()); // DONE
        System.out.println(dao.findAll()); // Done
        System.out.println(dao.findById(user.getId())); // Done
    }
}
