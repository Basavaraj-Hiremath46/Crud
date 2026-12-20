package com.basu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.basu.modal.Student;
import com.basu.repo.StudentRepo;

@Service
public class StudentService {

	
//	@Autowired StudentRepo repo;
//	public Student saveStudent(Student student) {
//		 return  repo.save(student);
//		
//	}
//	public List<Student> getStudentList() {
//		// TODO Auto-generated method stub
//		return repo.findAll();
//	}
//	public Student getStudentById(long student_id) {
//	//	Optional<Student> serched= repo.findById(student_id);
//		 return  repo.findById(student_id).orElseThrow(()->new RuntimeException("Student not found with id"+student_id));
//				 
//	}
//	public Student updateStudent(long student_id, Student student) {
//		Student existing=repo.findById(student_id).orElseThrow(()-> new RuntimeException("student not found"));
//		existing.setName(student.getName());
//		existing.setCollege(student.getCollege());
//		return repo.save(existing);
//	}
	
	

}
