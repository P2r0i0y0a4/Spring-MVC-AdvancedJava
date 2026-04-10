package mvcproject;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestProgram {
	

	@GetMapping("/hi")
	public String sayHi() {
		return "welcome.jsp";
	}

}
