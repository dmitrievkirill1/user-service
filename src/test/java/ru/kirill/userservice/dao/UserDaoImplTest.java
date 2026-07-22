package ru.kirill.userservice.dao;

import org.junit.jupiter.api.Test;
import ru.kirill.userservice.entity.User;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class UserDaoImplTest extends DaoTestBase {


    private final UserDao userDao = new UserDaoImpl(sessionFactory);


    @Test
    void saveUserTest() {

        User user = new User(
                "Kirill",
                "kirill@mail.com",
                25
        );


        userDao.save(user);


        assertNotNull(user.getId());


        User found = userDao.findById(user.getId());


        assertNotNull(found);

        assertEquals(
                "Kirill",
                found.getName()
        );

    }


    @Test
    void findByIdTest() {


        User user = new User(
                "Alex",
                "alex@mail.com",
                30
        );


        userDao.save(user);



        User found =
                userDao.findById(user.getId());


        assertNotNull(found);


        assertEquals(
                user.getEmail(),
                found.getEmail()
        );

    }



    @Test
    void updateUserTest() {


        User user = new User(
                "Bob",
                "bob@mail.com",
                20
        );


        userDao.save(user);



        user.setAge(21);


        userDao.update(user);



        User updated =
                userDao.findById(user.getId());


        assertEquals(
                21,
                updated.getAge()
        );

    }



    @Test
    void deleteUserTest() {


        User user = new User(
                "Delete",
                "delete@mail.com",
                18
        );


        userDao.save(user);



        userDao.delete(user);



        User deleted =
                userDao.findById(user.getId());


        assertNull(deleted);

    }



    @Test
    void findAllTest() {


        User user1 = new User(
                "User1",
                "user1@mail.com",
                20
        );


        User user2 = new User(
                "User2",
                "user2@mail.com",
                21
        );



        userDao.save(user1);
        userDao.save(user2);



        List<User> users =
                userDao.findAll();



        assertEquals(
                2,
                users.size()
        );

    }

}