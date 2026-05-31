package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BookController {
     
	@GetMapping("/book")
	public ModelAndView getMsg(@RequestParam String name , @RequestParam String author) {
		
	  System.out.println(name+author);	
	
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", name +"by"+author);
		mav.setViewName("index");
		
		return mav ;
	}
	
	
}
