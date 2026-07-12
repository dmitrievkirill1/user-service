package ru.kirill.userservice.service;

import ru.kirill.userservice.dao.UserDao;
import ru.kirill.userservice.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }


    public void createUser(String name, String email, Integer age) {

        try {

            User user = new User(
                    name,
                    email,
                    age
            );

            userDao.save(user);

            log.info("Создан пользователь: {}", user);

        } catch (Exception e) {

            log.error(
                    "Ошибка при создании пользователя: {}",
                    e.getMessage()
            );

            throw e;
        }
    }


    public User getUserById(Long id) {
        return userDao.findById(id);
    }


    public List<User> getAllUsers() {
        return userDao.findAll();
    }


    public void updateUser(User user) {
        userDao.update(user);
    }


    public void deleteUser(User user) {
        userDao.delete(user);
    }
}