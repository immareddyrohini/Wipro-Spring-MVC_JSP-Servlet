package com.gl.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class StudentController {
	
	
	@RequestMapping("/student")
	public String testStudent(Model model) {
		
		Student s = new Student("ravi", 20);
		
		model.addAttribute("student", s);
		
		return "showStudent";
		
	}
	
	
	@RequestMapping("/student/list")
	public String studentList(Model model) {
		
		List<Student> list = new ArrayList<>();
		
		list.add(new Student("raju",1));
		list.add(new Student("ashrith",1));
		list.add(new Student("shiva",1));
		list.add(new Student("ravi",1));
		
		model.addAttribute("studentlist", list);
		
		return "studentlist";
		
		
	}
	
	
	@RequestMapping("/studentform")
	public String studentForm() {
		
		return "studentForm";
	}

	
	@PostMapping("/studentdetails")
	public String studentDetails(@RequestParam("name") String name, @RequestParam("age") int age, Model model) {
		
		Student s = new Student(name, age);
		
		model.addAttribute("student", s);
		
		return "studentDetails";
		
	}
}
