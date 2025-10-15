package ru.lena.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import ru.lena.entity.UserEntity;



public interface UserRepo extends JpaRepository<UserEntity, Long> {
    UserEntity findByLogin(String login);
    UserEntity findByAuthToken(String authToken);
}