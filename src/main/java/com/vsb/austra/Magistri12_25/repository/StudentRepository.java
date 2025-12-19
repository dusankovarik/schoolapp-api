package com.vsb.austra.Magistri12_25.repository;

import com.vsb.austra.Magistri12_25.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

}
