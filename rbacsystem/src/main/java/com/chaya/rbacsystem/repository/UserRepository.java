package com.chaya.rbacsystem.repository;

import com.chaya.rbacsystem.entity.User;
import com.chaya.rbacsystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByRoles(Role role);

    boolean existsByEmail(String email);
}