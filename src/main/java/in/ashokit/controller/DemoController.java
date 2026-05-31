package in.ashokit.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DemoController {
 
	@GetMapping("/date")
	public ModelAndView getDate() {
		
		ModelAndView mav = new ModelAndView() ;
		
	        	LocalDate now = LocalDate.now() ;
	        	String date = "Today's Date is "+now ;
	        	
	        	mav.addObject("msg", date) ;
	        	mav.setViewName("index");
		
		return mav ;
	}
	
	
}
