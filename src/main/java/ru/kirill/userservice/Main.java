package ru.kirill.userservice;


import ru.kirill.userservice.console.ConsoleMenu;
import ru.kirill.userservice.dao.UserDao;
import ru.kirill.userservice.dao.UserDaoImpl;
import ru.kirill.userservice.service.UserService;
import ru.kirill.userservice.util.HibernateUtil;



public class Main {


    public static void main(String[] args) {


        UserDao userDao =
                new UserDaoImpl(
                        HibernateUtil.getSessionFactory()
                );


        UserService userService =
                new UserService(userDao);


        ConsoleMenu menu =
                new ConsoleMenu(userService);


        menu.start();


        HibernateUtil
                .getSessionFactory()
                .close();

    }

}