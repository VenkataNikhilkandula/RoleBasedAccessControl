package com.rbac.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rbac.entity.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
}