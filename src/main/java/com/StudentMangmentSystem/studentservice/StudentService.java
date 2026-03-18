package com.StudentMangmentSystem.studentservice;

import java.util.List;

import com.StudentMangmentSystem.entity.Student;

public interface StudentService {
	
	List<Student> getallstudents();
	
	Student saveStudent(Student student);
	
	Student getById(Long id);
	
	void deleteById(Long id);
	

	  
     
}
