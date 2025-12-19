package com.vsb.austra.Magistri12_25.repository;

import com.vsb.austra.Magistri12_25.entity.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubjectRepository extends JpaRepository<SubjectEntity, Integer> {
    Optional<SubjectEntity> findByName(String name);
}
