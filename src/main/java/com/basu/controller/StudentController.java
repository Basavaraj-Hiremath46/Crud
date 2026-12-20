package com.basu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.basu.modal.Student;
import com.basu.service.StudentService;


@RestController
public class StudentController {
	
	
	// @Autowired  StudentService studentService;
	 
	 
	@GetMapping("/home")
	public String getMessage()
	{
		return "Helllo";
	}


//	@PostMapping("/saveStudent")
//	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
//	    Student saved = studentService.saveStudent(student);
//	    return new ResponseEntity<>(saved, HttpStatus.CREATED);
//	}
//	
//	@GetMapping("/getStudentList")
//	public ResponseEntity<List<Student>>getStudentList()
//	{
//		List<Student> list=studentService.getStudentList();
//		return new ResponseEntity<List<Student>>(list,HttpStatus.OK);
//	}
//	
//	@GetMapping("/getStudentById/{id}")
//	public ResponseEntity<Student>getStudentById(@PathVariable("id") long  student_id)
//	{
//		Student searched=studentService.getStudentById(student_id);
//		return new ResponseEntity<Student>(searched,HttpStatus.OK);
//				
//	}
//	
//	
//	@PostMapping("/updateStudent/{id}")
//	public ResponseEntity<Student>updateStudent(@RequestBody Student student,@PathVariable("id") long  student_id)
//	
//	
//	{
//		Student updated=studentService.updateStudent(student_id,student);
//		return new ResponseEntity<Student>(updated,HttpStatus.OK);
//		
//	}
	
}
