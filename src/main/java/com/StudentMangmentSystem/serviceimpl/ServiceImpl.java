package com.StudentMangmentSystem.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentMangmentSystem.entity.Student;
import com.StudentMangmentSystem.studentservice.StudentService;

@Service
public class ServiceImpl implements StudentService {
	
    @Autowired
	com.StudentMangmentSystem.repository.StudentRepository StudentRepository;
	
	@Override
	public List<Student> getallstudents(){
		List<Student> list = StudentRepository.findAll();
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		return StudentRepository.save(student);
	}

	// ✅ CORRECT METHOD
	@Override
	public Student getById(Long id) {
		return StudentRepository.findById(id).orElse(null);
	}

	// ✅ CORRECT METHOD
	@Override
	public void deleteById(Long id) {
		StudentRepository.deleteById(id);
	}
}