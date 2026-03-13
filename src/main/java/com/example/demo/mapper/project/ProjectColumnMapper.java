package com.example.demo.mapper.project;

import com.example.demo.dto.project.ProjectColumnDTO;
import com.example.demo.entity_domain.project.ProjectColumn;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProjectColumnMapper {
    ProjectColumnMapper INSTANCE = Mappers.getMapper(ProjectColumnMapper.class);

    @Mapping(target = "pc_name", source = "name")
    @Mapping(target = "createdAt", source = "createdAt", dateFormat = "dd-MM-YYYY")
    ProjectColumnDTO toDTO(ProjectColumn projectColumn);

    @InheritInverseConfiguration
    ProjectColumn toEntity(ProjectColumnDTO projectColumnDTO);
}
