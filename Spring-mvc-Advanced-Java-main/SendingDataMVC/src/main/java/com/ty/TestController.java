package com.ty;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TestController {
	
	@GetMapping("/dialog")
	public String sendData(Model model) {
		model.addAttribute("name", "Vijay");
		model.addAttribute("dialog", "I am waiting");
		return "actor.jsp";
	}
	
	@GetMapping("/act")
	public String sendMessage(ModelMap modelmap) {
		List<String> actoress=Arrays.asList("Mamitha","saipallavi");
		modelmap.addAttribute("actores", actoress);
		
		return "actoress.jsp";
		
	}
	

	@GetMapping("/q")
	public ModelAndView saveData() {
		ModelAndView mv=new ModelAndView();
		mv.setViewName("king.jsp");
		mv.addObject("king", "Shivaji Mahaaj");
		mv.addObject("Queen", "JJ");
		return mv;

}
}