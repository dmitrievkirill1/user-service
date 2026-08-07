package ru.kirill.userservice.assembler;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import ru.kirill.userservice.controller.UserController;
import ru.kirill.userservice.dto.UserResponseDto;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class UserModelAssembler
        implements RepresentationModelAssembler<UserResponseDto, EntityModel<UserResponseDto>> {


    @Override
    public EntityModel<UserResponseDto> toModel(UserResponseDto user) {

        return EntityModel.of(user,
                linkTo(methodOn(UserController.class)
                        .getUserById(user.getId()))
                        .withSelfRel(),

                linkTo(methodOn(UserController.class)
                        .getAllUsers())
                        .withRel("all-users")
        );
    }
}