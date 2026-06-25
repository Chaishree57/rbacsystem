package com.chaya.rbacsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chaya.rbacsystem.entity.FileEntity;
import com.chaya.rbacsystem.entity.User;

import java.util.List;

public interface FileRepository extends JpaRepository<FileEntity,Long> {

    List<FileEntity> findByUploadedBy(User user);

    List<FileEntity> findBySharedWithContaining(User user);

    List<FileEntity> findByFileTypeAndSharedWithContaining(String fileType, User user);

}