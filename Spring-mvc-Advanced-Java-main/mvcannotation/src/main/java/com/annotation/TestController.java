package com.annotation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class TestController {
	
	@GetMapping("/hii")
	public String cap() {
		return "register.jsp";
	}
	
	 @PostMapping("/save")
	 public String login(HttpServletRequest req) {
	        return "welcome.jsp";
	    }

}