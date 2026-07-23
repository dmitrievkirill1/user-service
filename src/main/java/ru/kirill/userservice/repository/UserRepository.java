package ru.kirill.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kirill.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}