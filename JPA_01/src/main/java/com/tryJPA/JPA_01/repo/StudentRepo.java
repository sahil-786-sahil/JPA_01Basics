package com.tryJPA.JPA_01.repo;

import com.tryJPA.JPA_01.entity.StudentData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<StudentData, Long> {
}
