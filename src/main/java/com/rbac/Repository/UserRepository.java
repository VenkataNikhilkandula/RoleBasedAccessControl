package com.rbac.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rbac.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}