package ru.kirill.userservice;

import ru.kirill.userservice.console.ConsoleMenu;
import ru.kirill.userservice.dao.UserDao;
import ru.kirill.userservice.dao.UserDaoImpl;
import ru.kirill.userservice.service.UserService;
import ru.kirill.userservice.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        HibernateUtil.getSessionFactory();

        UserDao userDao = new UserDaoImpl();

        UserService userService = new UserService(userDao);

        ConsoleMenu menu = new ConsoleMenu(userService);

        menu.start();
    }
}