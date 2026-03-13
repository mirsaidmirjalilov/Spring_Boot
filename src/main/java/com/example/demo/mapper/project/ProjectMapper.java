package com.example.demo.mapper.project;

import com.example.demo.dto.project.ProjectDTO;
import com.example.demo.entity_domain.project.Project;
import com.example.demo.entity_domain.project.ProjectColumn;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.nio.file.Path;

@Mapper(
        componentModel = "spring",
        uses = {ProjectColumn.class}
)
public interface ProjectMapper {
    ProjectMapper INSTANCE = Mappers.getMapper(ProjectMapper.class);

    @Mapping(target = "createdAt", source = "createdAt", dateFormat = "dd-MM-YYYY")
    @Mapping(target = "path",source = "path",qualifiedByName = "pathToString")
    ProjectDTO toDto(Project project);

    @Mapping(target = "createdAt", source = "createdAt", dateFormat = "dd-MM-YYYY")
    @Mapping(target = "path",source = "path",qualifiedByName = "stringToPath")
    Project toEntity(ProjectDTO dto);

    @Named("pathToString")
    default String pathToString(Path path) {
        if (path == null) {
            return null;
        }
        return path.toString();
    }

    @Named("stringToPath")
    default Path stringToPath(String path) {
        if (path == null) {
            return null;
        }
        return Path.of(path);
    }
}
