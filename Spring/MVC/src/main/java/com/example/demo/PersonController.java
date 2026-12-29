package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {
	
	@GetMapping("/person")
	public String showForm(Model model) {
		Person p=new Person();
		model.addAttribute("person",p);
		return "person";
	}
	
	
	@PostMapping("/person")
	public String submitForm(@ModelAttribute("person") Person p) {
		return "View";
	}

}
