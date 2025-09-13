package com.gl.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Sample {
	
	
	@RequestMapping("/sample")
	public String sample() {
		return "sample";
	}
	
	@RequestMapping("/first")
	public String First() {
		return "first";
	}
	
	@GetMapping("/add")
	public String add( @RequestParam("a") int a, @RequestParam("b") int b, Model model){
		
		 int c = a+b;
		model.addAttribute("answer" ,c);
		return "add";
	}
	
	
	@RequestMapping("/mul")
	public String getMul() {
		
		return "mulform";
	}
	
	
	@PostMapping("findmul")
	public String sendMul(@RequestParam("a") int a, @RequestParam("b") int b, Model model) {
		
		int c = a * b ;
		model.addAttribute("answer", c);
		
		return "mulanswer";
	}

}

