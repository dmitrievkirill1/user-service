package ru.kirill.userservice.service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.kirill.userservice.dao.UserDao;
import ru.kirill.userservice.entity.User;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class UserServiceTest {


    @Mock
    private UserDao userDao;


    private UserService userService;



    @BeforeEach
    void setUp(){

        MockitoAnnotations.openMocks(this);

        userService = new UserService(userDao);

    }



    @Test
    void createUserTest(){

        userService.createUser(
                "Kirill",
                "kirill@mail.com",
                25
        );


        verify(userDao)
                .save(any(User.class));

    }



    @Test
    void getUserByIdTest(){


        User user = new User(
                "Kirill",
                "kirill@mail.com",
                25
        );


        when(userDao.findById(1L))
                .thenReturn(user);



        User result =
                userService.getUserById(1L);



        assertNotNull(result);

        assertEquals(
                "Kirill",
                result.getName()
        );


        verify(userDao)
                .findById(1L);

    }



    @Test
    void getAllUsersTest(){


        List<User> users = List.of(
                new User("A","a@mail.com",20),
                new User("B","b@mail.com",30)
        );


        when(userDao.findAll())
                .thenReturn(users);



        List<User> result =
                userService.getAllUsers();



        assertEquals(
                2,
                result.size()
        );


        verify(userDao)
                .findAll();

    }




    @Test
    void updateUserTest(){


        User user = new User(
                "Kirill",
                "kirill@mail.com",
                25
        );


        userService.updateUser(user);


        verify(userDao)
                .update(user);

    }



    @Test
    void deleteUserTest(){


        User user = new User(
                "Kirill",
                "kirill@mail.com",
                25
        );


        userService.deleteUser(user);


        verify(userDao)
                .delete(user);

    }

}