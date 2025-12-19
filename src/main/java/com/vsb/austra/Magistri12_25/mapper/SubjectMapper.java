package com.vsb.austra.Magistri12_25.mapper;

import com.vsb.austra.Magistri12_25.dto.SubjectDTO;
import com.vsb.austra.Magistri12_25.entity.SubjectEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    SubjectEntity toEntity(SubjectDTO source);
    SubjectDTO toDto(SubjectEntity source);
}