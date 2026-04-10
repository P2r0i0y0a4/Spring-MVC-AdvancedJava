package com.ty;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Test {

	@GetMapping("/log")
	public String login() {
		return "register.jsp";
	}
	@PostMapping("/register")
	public String register(HttpServletRequest request) {
		String uname=request.getParameter("username");
		return "success.jsp";
	}
}
