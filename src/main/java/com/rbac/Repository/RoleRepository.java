package com.rbac.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rbac.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}