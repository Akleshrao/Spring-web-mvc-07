package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {
      
	
	@GetMapping("/welcome")
	public ModelAndView getWelcomeMsg() {
		
		
		ModelAndView mav = new ModelAndView() ;
		
		mav.addObject("msg","Welcome to World Of Spring Web MVC") ;
		
		mav.setViewName("index");
		
		return mav ;
		
	}
	
	@GetMapping("/greet")
	public ModelAndView greetMsg() {
		
		ModelAndView mav = new ModelAndView() ;
		mav.addObject("msg", "Good Evening....") ;
		mav.setViewName("index");
		return mav ;
	}
}
