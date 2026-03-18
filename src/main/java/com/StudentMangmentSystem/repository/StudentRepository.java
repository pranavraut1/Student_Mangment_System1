package com.StudentMangmentSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentMangmentSystem.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
