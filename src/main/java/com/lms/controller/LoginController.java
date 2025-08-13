package com.lms.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.ui.Model;


@Controller
public class LoginController {
	
	@RequestMapping("/home") 
	public String home() {
		return "home";
	}
	@GetMapping("/login")
	public String login(@RequestParam(required = false) Boolean error, @RequestParam(required = false) Boolean logout,
			Model model) {
		if (error != null) {
			model.addAttribute("error", "Invalid username or password");
		}
		if (logout != null) {
			model.addAttribute("logout", true);
		}
		return "login";
	}

}
