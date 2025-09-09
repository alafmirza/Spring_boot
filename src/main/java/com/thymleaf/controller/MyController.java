package com.thymleaf.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;




@Controller
public class MyController {

	
	@GetMapping("/print")
	public String welcome(Model model) {
		
		String name="Alaf mirza Baig";
		
       model.addAttribute("Name",name);
		
		return "index";
	}
	
	
	@GetMapping("/loop")
	public String loop(Model model) {
		
		 List<Integer> list1  = List.of(27,66,97,10,6);
		    
		 model.addAttribute("List", list1);
		 
		 
		return "index" ;
	}
	
	@GetMapping("/conditions")
	public String ConditionHandling(Model model) {
		
		int a = 25;
		int b = 19;
		
		model.addAttribute("number1",a);
		model.addAttribute("number2",b);
		
		return "condition";
		
		
	}
	
	
	@GetMapping("/service")
	public String fragmentHandler(Model model) {
		String name = "this data is from controller";
		
		model.addAttribute("title1",name);
		model.addAttribute("title2",LocalDate.now().toString());
		
		
		return "service";
	}
	
	@GetMapping("/about")
	public String tempInheritHandler() {
		
		
		return "about";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
