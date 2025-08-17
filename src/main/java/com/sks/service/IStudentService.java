package com.sks.service;

import java.util.List;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.sks.entity.Student;

public interface IStudentService {

	
	public Page<Student> getAllStd(Pageable p);
	
	public String addStd(Student std);
	
	public Student serchById(Long rollNo);
	public String updateStd(Student std);
	
	public String delete(Long rollno);
	
	public List<Student> search(Example<Student> e);

}
