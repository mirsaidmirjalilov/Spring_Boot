package com.example.demo.controller;

import com.example.demo.dto.project.ProjectColumnDTO;
import com.example.demo.dto.project.ProjectDTO;
import com.example.demo.entity_domain.project.Project;
import com.example.demo.entity_domain.project.ProjectColumn;
import com.example.demo.mapper.project.ProjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectController {
    private final ProjectMapper projectMapper;

    public ProjectController(ProjectMapper projectMapper) {
        this.projectMapper = projectMapper;
    }

    @Operation(summary = "endpoint to create project manually")
    @GetMapping("/toEntity")
    public Project toEntity() {
        List<ProjectColumnDTO> projectColumnDTOS = List.of(
                new ProjectColumnDTO(1, "wfwf", "ethgr", LocalDateTime.now().toString()),
                new ProjectColumnDTO(2,"oskv","mcbbw",LocalDateTime.now().toString())
                );

        return projectMapper.toEntity(
                new ProjectDTO(
                        1,
                        "wefwf",
                        Path.of("C:\\Users\\mirsa\\IdeaProjects\\Spring_Boot").toString(),
                        projectColumnDTOS,
                        LocalDateTime.now()
                )
        );
    }

    @Operation(summary = "endpoint to create ProjectDTO manually")
    @GetMapping("/toDTO")
    public ProjectDTO toDTO() {
        return projectMapper.toDto(
                new Project("2", "wwg", Path.of("C:\\Users\\mirsa\\IdeaProjects\\Spring_Boot"), List.of(
                        new ProjectColumn("1", "To Do", "Tasks that need to be done"),
                        new ProjectColumn("2", "In Progress", "Tasks that are currently being worked on"),
                        new ProjectColumn("3", "Done", "Tasks that have been completed")
                )
                )
        );
    }
}
