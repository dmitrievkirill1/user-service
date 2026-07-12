package ru.kirill.userservice.console;

import ru.kirill.userservice.entity.User;
import ru.kirill.userservice.service.UserService;

import java.util.Scanner;

public class ConsoleMenu {

    private final UserService userService;
    private final Scanner scanner;


    public ConsoleMenu(UserService userService) {
        this.userService = userService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        while (true) {
            try {

                System.out.println("1. Создать пользователя");
                System.out.println("2. Найти пользователя");
                System.out.println("3. Показать всех");
                System.out.println("4. Удалить пользователя");
                System.out.println("5. Обновить пользователя");
                System.out.println("0. Выход");

                int choice = scanner.nextInt();


                switch (choice) {
                    case 1:

                        System.out.println("Введите имя:");
                        String name = scanner.next();

                        System.out.println("Введите email:");
                        String email = scanner.next();

                        System.out.println("Введите возраст:");
                        Integer age = scanner.nextInt();

                        userService.createUser(name, email, age);

                        System.out.println("Пользователь создан");

                        break;

                    case 2: {

                        System.out.println("Введите id пользователя:");

                        Long id = scanner.nextLong();

                        User user = userService.getUserById(id);

                        if (user != null) {
                            System.out.println(user);
                        } else {
                            System.out.println("Пользователь не найден");
                        }

                        break;
                    }

                    case 3: {

                        var users = userService.getAllUsers();

                        if (users.isEmpty()) {
                            System.out.println("Пользователей нет");
                        } else {
                            users.forEach(System.out::println);
                        }

                        break;
                    }

                    case 4: {

                        System.out.println("Введите id пользователя для удаления:");

                        Long deleteId = scanner.nextLong();

                        User deleteUser = userService.getUserById(deleteId);

                        if (deleteUser != null) {
                            userService.deleteUser(deleteUser);
                            System.out.println("Пользователь удалён");
                        } else {
                            System.out.println("Пользователь не найден");
                        }

                        break;
                    }
                    case 5: {

                        System.out.println("Введите id пользователя:");

                        Long updateId = scanner.nextLong();

                        User user = userService.getUserById(updateId);

                        if (user != null) {

                            System.out.println("Введите новое имя:");

                            String newName = scanner.next();

                            System.out.println("Введите новый возраст:");

                            Integer newAge = scanner.nextInt();


                            user.setName(newName);
                            user.setAge(newAge);


                            userService.updateUser(user);

                            System.out.println("Пользователь обновлён");

                        } else {

                            System.out.println("Пользователь не найден");

                        }

                        break;
                    }

                    case 0:
                        return;


                    default:
                        System.out.println("Неизвестная команда");
                }
            } catch (Exception e) {

                System.out.println("Произошла ошибка: " + e.getMessage());

            }
        }
    }
}