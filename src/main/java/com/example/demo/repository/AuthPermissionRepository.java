package com.example.demo.repository;

import com.example.demo.entity_domain.AuthPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthPermissionRepository extends JpaRepository<AuthPermission, Integer> {
    @Query(nativeQuery = true,
            value = "select ap.* from auth_permissions ap join auth_role_permissions arp on ap.id=arp.permission_id where arp.role_id=:roleId;")
    List<AuthPermission> findAuthPermissionsByRoleId(@Param("roleId") Long roleId);
}
