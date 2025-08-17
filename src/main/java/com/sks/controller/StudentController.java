package com.sks.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sks.entity.Student;
import com.sks.repo.StudentRepo;
import com.sks.service.StudentServoceImp;

@Controller
public class StudentController {

   
	
	@Autowired
	private StudentServoceImp stdsi;

    
	@GetMapping("/")
	public String showHomePage()
	{
		return "home";
	}

	@GetMapping("/view")
	public String getAllStudent( @PageableDefault(page = 0,size=3,sort="sdept",direction = Sort.Direction.ASC)Pageable pageable ,Map <String, Object> map) {
		Page<Student> page=stdsi.getAllStd(pageable);
		
		map.put("stdData", page);
		map.put("currentPage", page.getNumber()+1);
		map.put("totalPages", page.getTotalPages()-1);
		return "viewAll";
	}
	@GetMapping("/add")
	public String shoRegPage(Map<String,Object> map)
	{
		
		return "regPage";
	}
	
	@PostMapping("/save")
	public String showData(@ModelAttribute("st")Student student,RedirectAttributes rda)
	{
		String msg=stdsi.addStd(student);
		rda.addFlashAttribute("smsg", msg);
		return"redirect:/";
	}
	
	@GetMapping("/edit")
	public String showEdit(@RequestParam Long no, @ModelAttribute("st") Student student)
	{
		Student serchById = stdsi.serchById(no);
		System.out.println(serchById);
		
	     BeanUtils.copyProperties(serchById,student );
	     
	     return "editStudent";
	}
	
	@PostMapping("/edit")
	public String showUpdate(RedirectAttributes rda,@ModelAttribute("st") Student student)
	{
		String updateStd = stdsi.updateStd(student);
		System.out.println(updateStd);
		rda.addFlashAttribute("umsg", updateStd);
		return"redirect:view";
	}
	@GetMapping("/delete")
	public String showDelate(RedirectAttributes rda,@RequestParam Long no)
	{
		String delete = stdsi.delete(no);
		rda.addFlashAttribute("dmsg", delete);
		return"redirect:view";
	}
	
	@PostMapping("/serch")
	public String getSearchZ(@ModelAttribute("st")Student student,RedirectAttributes rda)
	{
		Example<Student> estd=Example.of(student);
		List<Student> search = stdsi.search(estd);
		rda.addFlashAttribute("emsg", search);
		return "redirect:/";
	}
}
