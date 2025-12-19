package com.vsb.austra.Magistri12_25.mapper;

import com.vsb.austra.Magistri12_25.dto.GradeDTO;
import com.vsb.austra.Magistri12_25.entity.GradeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {StudentMapper.class, SubjectMapper.class})
public interface GradeMapper {
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "subject", ignore = true)
    GradeEntity toEntity(GradeDTO source);
    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "subjectId", source = "subject.id")
    GradeDTO toDto(GradeEntity source);

    GradeEntity updateEntity(GradeDTO source, @MappingTarget GradeEntity target);
}
