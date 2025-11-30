package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.model.Projection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.sql.Time;
import java.time.format.DateTimeFormatter;

@Mapper (componentModel = "spring")
public interface ProjectionMapper {

    @Mapping (target = "name", source = "timeOfProjection")
    ProjectionDto toDto(Projection p);

    default String map(Time time) {
        if (time == null) return null;
        return time.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
