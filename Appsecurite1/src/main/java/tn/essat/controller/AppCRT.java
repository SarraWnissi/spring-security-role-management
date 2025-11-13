package tn.essat.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class AppCRT {
	
	@GetMapping("/home")
	public String f1(Model m) {
		return "page1";
	}
	
	@GetMapping("/add")
	public String f2(Model m) {
		return "page2";
	}
	
	@GetMapping("/delete")
	public String f3(Model m) {
		return "page3";
	}
}
