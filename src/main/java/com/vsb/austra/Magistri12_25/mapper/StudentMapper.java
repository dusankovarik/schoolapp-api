package com.vsb.austra.Magistri12_25.mapper;

import com.vsb.austra.Magistri12_25.dto.StudentDTO;
import com.vsb.austra.Magistri12_25.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {
    StudentEntity toEntity(StudentDTO source);
    StudentDTO toDto(StudentEntity source);
}
