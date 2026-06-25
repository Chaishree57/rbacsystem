package com.chaya.rbacsystem.controller;

import com.chaya.rbacsystem.dto.ShareRequest;
import com.chaya.rbacsystem.entity.FileEntity;
import com.chaya.rbacsystem.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileEntity> upload(

            @RequestParam("file") MultipartFile file,

            @RequestParam("type") String type,

            Authentication auth

    ){

        return ResponseEntity.ok(

                fileService.uploadFile(file,auth.getName(),type)

        );

    }

    @GetMapping("/my")
    public ResponseEntity<List<FileEntity>> myFiles(Authentication auth){

        return ResponseEntity.ok(

                fileService.getFilesForUser(auth.getName())

        );

    }

    @PostMapping("/share")
    public ResponseEntity<?> share(

            @RequestBody ShareRequest request,

            Authentication auth){

        fileService.shareFile(

                request.getFileId(),

                request.getEmails(),

                auth.getName()

        );

        return ResponseEntity.ok("Shared");

    }

    @GetMapping("/download/{id}")
    public ResponseEntity<?> download(

            @PathVariable Long id,

            Authentication auth){

        byte[] data = fileService.downloadFile(id,auth.getName());

        return ResponseEntity.ok()

                .contentType(MediaType.APPLICATION_OCTET_STREAM)

                .body(new ByteArrayResource(data));

    }

}