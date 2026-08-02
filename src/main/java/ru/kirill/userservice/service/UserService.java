package ru.kirill.userservice.service;

import org.springframework.stereotype.Service;
import ru.kirill.userservice.dto.UserRequestDto;
import ru.kirill.userservice.dto.UserResponseDto;
import ru.kirill.userservice.dto.NotificationMessage;
import ru.kirill.userservice.entity.User;
import ru.kirill.userservice.kafka.NotificationProducer;
import ru.kirill.userservice.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final NotificationProducer notificationProducer;


    public UserService(UserRepository userRepository,
                       NotificationProducer notificationProducer) {
        this.userRepository = userRepository;
        this.notificationProducer = notificationProducer;
    }


    public UserResponseDto createUser(UserRequestDto dto) {

        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge()
        );

        User savedUser = userRepository.save(user);


        notificationProducer.sendNotification(
                new NotificationMessage(
                        "CREATE",
                        savedUser.getEmail()
                )
        );


        return convertToResponse(savedUser);
    }


    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        return convertToResponse(user);
    }


    public UserResponseDto updateUser(Long id, UserRequestDto dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());


        User updatedUser = userRepository.save(user);


        return convertToResponse(updatedUser);
    }


    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        userRepository.delete(user);


        notificationProducer.sendNotification(
                new NotificationMessage(
                        "DELETE",
                        user.getEmail()
                )
        );
    }



    private UserResponseDto convertToResponse(User user) {

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt()
        );
    }
}