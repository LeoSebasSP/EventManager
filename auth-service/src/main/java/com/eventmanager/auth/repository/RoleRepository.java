package com.eventmanager.auth.repository;

import com.eventmanager.auth.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Short> {
}
