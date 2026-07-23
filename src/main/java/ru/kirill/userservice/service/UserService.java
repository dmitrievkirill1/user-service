package ru.kirill.userservice.service;

import org.springframework.stereotype.Service;
import ru.kirill.userservice.repository.UserRepository;
import ru.kirill.userservice.dto.UserRequestDto;
import ru.kirill.userservice.dto.UserResponseDto;
import ru.kirill.userservice.entity.User;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public UserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return convertToDto(user);
    }

    public UserResponseDto createUser(UserRequestDto dto) {

        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge()
        );

        User savedUser = userRepository.save(user);

        return convertToDto(savedUser);
    }

    public UserResponseDto updateUser(Long id, UserRequestDto dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());

        User updatedUser = userRepository.save(user);

        return convertToDto(updatedUser);
    }

    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }

        userRepository.deleteById(id);
    }

    private UserResponseDto convertToDto(User user) {

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt()
        );
    }
}
