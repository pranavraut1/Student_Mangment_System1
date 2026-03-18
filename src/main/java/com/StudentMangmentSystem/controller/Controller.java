package com.StudentMangmentSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.StudentMangmentSystem.entity.Student;
import com.StudentMangmentSystem.studentservice.StudentService;

@org.springframework.stereotype.Controller
public class Controller {
	
	@Autowired
	private StudentService service;

    @GetMapping("/home")
    public String home() {
        return "home";  
    }
    
    @GetMapping("/students")
    public String getAllStudents(Model model){
    	model.addAttribute("students", service.getallstudents());
    	return "students";
    }
    
    @GetMapping("/students/new")
    public String createstudentFrom(Model model) {
    	Student student = new Student();
        model.addAttribute("student", student); // ✅ FIXED (was wrong)
        return "create-student";
    }
    
    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.saveStudent(student);
        return "redirect:/students";
    }
    
    // ✅ EDIT
    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "edit_student"; // ⚠️ match your file name
    }
    
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable Long id, 
                                @ModelAttribute("student") Student student){
    	
    	Student existingStudent = service.getById(id);
    	
    	existingStudent.setFirstName(student.getFirstName());
    	existingStudent.setLastName(student.getLastName());
    	existingStudent.setEmail(student.getEmail());
    	
    	service.saveStudent(existingStudent);
    	
    	return "redirect:/students";
    }
    
    // ✅ DELETE
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id){
        service.deleteById(id); // ✅ FIXED
        return "redirect:/students";
    }

    // ✅ VIEW
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        Student student = service.getById(id);
        model.addAttribute("student", student);
        return "view-student";
    }
}