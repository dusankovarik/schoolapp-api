package com.vsb.austra.Magistri12_25.service;

import com.vsb.austra.Magistri12_25.dto.SubjectDTO;
import com.vsb.austra.Magistri12_25.entity.SubjectEntity;
import com.vsb.austra.Magistri12_25.mapper.SubjectMapper;
import com.vsb.austra.Magistri12_25.repository.SubjectRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubjectService {
    private SubjectRepository subjectRepository;
    private SubjectMapper subjectMapper;

    @Autowired
    public SubjectService(SubjectRepository subjectRepository, SubjectMapper subjectMapper) {
        this.subjectRepository = subjectRepository;
        this.subjectMapper = subjectMapper;
    }

    public List<SubjectDTO> getSubjects() {
        List<SubjectEntity> SubjectEntities = subjectRepository.findAll();
        List<SubjectDTO> result = new ArrayList<>();
        for (SubjectEntity entity : SubjectEntities) {
            result.add(subjectMapper.toDto(entity));
        }
        return result;
    }

    public SubjectDTO getSubjectByName(String name) {
        SubjectEntity subjectByName = subjectRepository.findByName(name).orElseThrow(EntityNotFoundException::new);
        return subjectMapper.toDto(subjectByName);
    }

    public SubjectDTO addSubject(SubjectDTO subjectDTO) {
        SubjectEntity entity = subjectMapper.toEntity(subjectDTO);
        SubjectEntity savedEntity = subjectRepository.save(entity);
        return subjectMapper.toDto(savedEntity);
    }
    public SubjectDTO editSubject(int subjectId, SubjectDTO subjectDTO) {
        if (!subjectRepository.existsById(subjectId)){
            throw new EntityNotFoundException("Subject with id " + subjectId + " wasn't found");
        }
        SubjectEntity entity = subjectMapper.toEntity(subjectDTO);
        entity.setId(subjectId);
        SubjectEntity saved = subjectRepository.save(entity);
        return subjectMapper.toDto(saved);
    }
    public SubjectDTO removeSubject(int subjectId) {
        SubjectEntity entity = subjectRepository.findById(subjectId).orElseThrow(EntityNotFoundException::new);
        SubjectDTO model = subjectMapper.toDto(entity);
        subjectRepository.delete(entity);
        return model;
    }
}
