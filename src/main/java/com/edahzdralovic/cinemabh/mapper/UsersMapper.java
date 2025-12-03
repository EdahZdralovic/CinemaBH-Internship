package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.UsersDto;
import com.edahzdralovic.cinemabh.model.Users;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface UsersMapper {
    //in dto there is password collum and in model it is called passwordHash
    //but not mapped because nto needed for dto to have it
    UsersDto toDto(Users user);
    Users toEntity(UsersDto usersDto);
}
