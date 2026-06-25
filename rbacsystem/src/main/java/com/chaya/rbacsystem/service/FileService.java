package com.chaya.rbacsystem.service;

import com.chaya.rbacsystem.entity.FileEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

    FileEntity uploadFile(MultipartFile file, String email, String fileType);

    List<FileEntity> getFilesForUser(String email);

    void shareFile(Long fileId, List<String> emails, String ownerEmail);

    byte[] downloadFile(Long fileId, String email);

}