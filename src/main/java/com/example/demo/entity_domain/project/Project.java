package com.example.demo.entity_domain.project;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class Project {
    private String id;
    private String name;
    private Path path;
    private List<ProjectColumn> columns;
    private LocalDateTime createdAt =  LocalDateTime.now();

    public Project() {
    }

    public Project(String id, String name, Path path, List<ProjectColumn> columns) {
        this.id = id;
        this.name = name;
        this.path = path;
        this.columns = columns;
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

    public Path getPath() {
        return path;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    public List<ProjectColumn> getColumns() {
        return columns;
    }

    public void setColumns(List<ProjectColumn> columns) {
        this.columns = columns;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
