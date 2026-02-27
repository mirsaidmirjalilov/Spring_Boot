package com.example.demo.repository;

import com.example.demo.entity_domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "odamlar", collectionResourceRel = "odamlar", itemResourceRel = "odam")
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);
}
