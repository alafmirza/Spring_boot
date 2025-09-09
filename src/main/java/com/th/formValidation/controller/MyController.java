package com.th.formValidation.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.th.formValidation.entity.User;

import jakarta.validation.Valid;



@Controller
public class MyController {
	
	@GetMapping("/form")
	public String formHandler(Model model) {
	
		 model.addAttribute("user", new User());
		return "form";
		
	}
	
	@PostMapping("/process")
	public String submithandler(@Valid @ModelAttribute("user") User u ,BindingResult result){
		
		if(result.hasErrors()) {
			return "form";
		}
	return "sucess";
}
	}
