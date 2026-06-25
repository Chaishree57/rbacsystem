package com.chaya.rbacsystem.controller;

import com.chaya.rbacsystem.entity.User;
import com.chaya.rbacsystem.entity.FileEntity;
import com.chaya.rbacsystem.repository.UserRepository;
import com.chaya.rbacsystem.repository.FileRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;

    private final FileRepository fileRepository;

    // all users
    @GetMapping("/users")
    public ResponseEntity<Page<User>> users(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(

                userRepository.findAll(pageable)
        );
    }

    // all files
    @GetMapping("/files")
    public ResponseEntity<Page<FileEntity>> files(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(

                fileRepository.findAll(pageable)
        );
    }
}