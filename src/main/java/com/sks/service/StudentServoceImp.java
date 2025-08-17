package com.sks.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.sks.controller.StudentController;
import com.sks.entity.Student;
import com.sks.repo.StudentRepo;

@Service
public class StudentServoceImp implements IStudentService {

   
	@Autowired
	private StudentRepo stdr;

    
	
	@Override
	public Page<Student> getAllStd(Pageable p) {
		
		return stdr.findAll(p);
	}

	@Override
	public String addStd(Student std) {
		Student save = stdr.save(std);
		if(save!=null) {
			return "Student Register Sucessfull!!!";
				
			
		}
		else {
			return "Invalid Details";
		}
	}

	@Override
	public String updateStd(Student std) {
		Optional<Student> os=stdr.findById(std.getRollNo());
		
		if(os.isPresent())
		{
			stdr.save(std);
		return "Updated!!";
		}
		else {
			return "Not Update";
		}
		
	}

	@Override
	public String delete(Long rollno) {
		Optional<Student> ostd=stdr.findById(rollno);
		if(ostd.isPresent())
		{
			stdr.deleteById(rollno);
			return "derlated";
		}
		else {
			return "not delated";
		}
		
	}

	@Override
	public List<Student> search(Example<Student> e) {
		
		return stdr.findAll(e);
	}
	
	
	 

	@Override
	public Student serchById(Long rollNo) {
		
		return stdr.getById(rollNo);
	}

}
