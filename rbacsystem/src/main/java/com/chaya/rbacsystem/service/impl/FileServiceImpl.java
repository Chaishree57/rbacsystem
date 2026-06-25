package com.chaya.rbacsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.chaya.rbacsystem.entity.*;
import com.chaya.rbacsystem.repository.FileRepository;
import com.chaya.rbacsystem.repository.UserRepository;
import com.chaya.rbacsystem.service.FileService;
import com.chaya.rbacsystem.util.EncryptionUtil;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;
    private final UserRepository userRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public FileEntity uploadFile(MultipartFile file, String email, String fileType) {

        try {

            User doctor = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String filePath = uploadDir + file.getOriginalFilename();

            byte[] encryptedData = EncryptionUtil.encrypt(file.getBytes());

            Files.write(new File(filePath).toPath(), encryptedData);

            FileEntity fileEntity = FileEntity.builder()
                    .fileName(file.getOriginalFilename())
                    .filePath(filePath)
                    .fileType(FileType.valueOf(fileType))
                    .uploadedBy(doctor)
                    .uploadedAt(LocalDateTime.now())
                    .build();

            return fileRepository.save(fileEntity);

        } catch(Exception e){

            throw new RuntimeException(e.getMessage());

        }

    }

    @Override
    public List<FileEntity> getFilesForUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isDoctor = user.getRoles()
                .stream()
                .anyMatch(r->r.getName().equals("DOCTOR"));

        if(isDoctor){

            return fileRepository.findByUploadedBy(user);

        }

        return fileRepository.findBySharedWithContaining(user);

    }

    @Override
public void shareFile(Long fileId, List<String> emails, String ownerEmail) {

    User owner = userRepository.findByEmail(ownerEmail)
            .orElseThrow(() -> new RuntimeException("Owner not found"));

    FileEntity file = fileRepository.findById(fileId)
            .orElseThrow(() -> new RuntimeException("File not found"));

    for(String email : emails){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        file.getSharedWith().add(user);

    }

    fileRepository.save(file);

}

    @Override
    public byte[] downloadFile(Long fileId,String email){

        try{

            FileEntity file = fileRepository.findById(fileId)
                    .orElseThrow();

            byte[] encryptedData =
                    Files.readAllBytes(new File(file.getFilePath()).toPath());

            return EncryptionUtil.decrypt(encryptedData);

        }
        catch(Exception e){

            throw new RuntimeException(e.getMessage());

        }

    }

}