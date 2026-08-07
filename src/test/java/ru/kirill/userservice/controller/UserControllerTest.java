package ru.kirill.userservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;

import ru.kirill.userservice.assembler.UserModelAssembler;
import ru.kirill.userservice.dto.UserRequestDto;
import ru.kirill.userservice.dto.UserResponseDto;
import ru.kirill.userservice.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(UserController.class)
class UserControllerTest {


    @Autowired
    private MockMvc mockMvc;


    @Autowired
    private ObjectMapper objectMapper;


    @MockBean
    private UserService userService;


    @MockBean
    private UserModelAssembler userModelAssembler;



    @Test
    void shouldCreateUser() throws Exception {

        UserResponseDto response =
                new UserResponseDto(
                        1L,
                        "Kirill",
                        "kirill@mail.com",
                        25,
                        LocalDateTime.now()
                );


        when(userService.createUser(any(UserRequestDto.class)))
                .thenReturn(response);


        UserRequestDto request =
                new UserRequestDto(
                        "Kirill",
                        "kirill@mail.com",
                        25
                );


        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name")
                        .value("Kirill"));


        verify(userService)
                .createUser(any(UserRequestDto.class));
    }



    @Test
    void shouldGetAllUsers() throws Exception {


        UserResponseDto user =
                new UserResponseDto(
                        1L,
                        "Kirill",
                        "kirill@mail.com",
                        25,
                        LocalDateTime.now()
                );


        when(userService.getAllUsers())
                .thenReturn(List.of(user));


        when(userModelAssembler.toModel(any(UserResponseDto.class)))
                .thenReturn(EntityModel.of(user));


        mockMvc.perform(get("/users"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Kirill"));
    }



    @Test
    void shouldDeleteUser() throws Exception {


        doNothing()
                .when(userService)
                .deleteUser(1L);


        mockMvc.perform(delete("/users/1"))

                .andExpect(status().isNoContent());


        verify(userService)
                .deleteUser(1L);
    }

}