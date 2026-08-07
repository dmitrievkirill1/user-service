package ru.kirill.userservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.kirill.userservice.dto.UserRequestDto;
import ru.kirill.userservice.dto.UserResponseDto;
import ru.kirill.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import org.springframework.hateoas.EntityModel;
import ru.kirill.userservice.assembler.UserModelAssembler;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final UserModelAssembler userModelAssembler;
    public UserController(
            UserService userService,
            UserModelAssembler userModelAssembler) {

        this.userService = userService;
        this.userModelAssembler = userModelAssembler;
    }

    // Получить всех пользователей
    @Operation(
            summary = "Получить список пользователей",
            description = "Возвращает всех пользователей из базы данных"
    )
    @GetMapping
    public List<EntityModel<UserResponseDto>> getAllUsers() {

        return userService.getAllUsers()
                .stream()
                .map(userModelAssembler::toModel)
                .toList();
    }

    // Получить пользователя по id
    @Operation(
            summary = "Получить пользователя по ID",
            description = "Возвращает пользователя по идентификатору"
    )
    @GetMapping("/{id}")
    public EntityModel<UserResponseDto> getUserById(@PathVariable Long id) {

        UserResponseDto user = userService.getUserById(id);

        return userModelAssembler.toModel(user);
    }

    // Создать пользователя
    @Operation(
            summary = "Создать пользователя",
            description = "Создаёт нового пользователя"
    )
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(
            @RequestBody UserRequestDto dto) {

        UserResponseDto created = userService.createUser(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    // Обновить пользователя
    @Operation(
            summary = "Обновить пользователя",
            description = "Изменяет данные существующего пользователя"
    )
    @PutMapping("/{id}")
    public UserResponseDto updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDto dto) {

        return userService.updateUser(id, dto);
    }

    // Удалить пользователя
    @Operation(
            summary = "Удалить пользователя",
            description = "Удаляет пользователя по идентификатору"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}