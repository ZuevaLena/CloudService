package ru.lena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.lena.entity.FileEntity;
import ru.lena.entity.UserEntity;

import java.util.List;
import java.util.Optional;

public interface FileRepo extends JpaRepository<FileEntity, Long> {
    List<FileEntity> findAllByUser(UserEntity user);
    Optional<FileEntity> findByUserAndFilename(UserEntity user, String filename);
}