package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionInfoDto;
import com.edahzdralovic.cinemabh.model.Projection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.sql.Time;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface ProjectionMapper{

   @Mapping(target = "name", source = "timeOfProjection")
   ProjectionDto toDto(Projection p);

   @Mapping(target = "id", source = "id")
   @Mapping(target = "dateOfProjection", source = "dateOfProjection")
   @Mapping(target = "timeOfProjection", source = "timeOfProjection")
   ProjectionInfoDto toInfoDto(Projection projection);

   default String map(Time time){
      if(time == null) return null;
      return time.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
   }

}
