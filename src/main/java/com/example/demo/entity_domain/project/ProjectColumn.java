package com.example.demo.entity_domain.project;

import java.time.LocalDateTime;

public class ProjectColumn {
    private String id;
    private String name;
    private String description;
    private LocalDateTime createdAt =  LocalDateTime.now();

    public ProjectColumn(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        createdAt = LocalDateTime.now();
    }

    public ProjectColumn() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
