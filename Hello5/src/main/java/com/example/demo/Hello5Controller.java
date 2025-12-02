package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

//@RestController
@Controller
public class Hello5Controller {
	@GetMapping("/hello5")
	public ModelAndView sayHello(@RequestParam("name") String name,
			ModelAndView mav) {
		mav.setViewName("hello");
		mav.addObject("name", name);
		return mav;
	}
}

//@RestController
//public class Hello5Controller {
//	@GetMapping("/hello5")
//	public String sayHello(@RequestParam("name") String name,
//			Model model) {
//		model.addAttribute("name", name);
//		return "hello";
//	}
//}
