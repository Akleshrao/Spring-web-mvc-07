package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CourseController {
   
	@GetMapping("/course")
	public ModelAndView getCourse(@RequestParam String cname , @RequestParam String trainer) {
		
		
		ModelAndView mav = new ModelAndView();
		
		String content = "Course Name is "+cname+" and Trainer is "+trainer ;
		
		mav.addObject("msg", content) ;
		
		mav.setViewName("index");
		
		
		
		return mav ;
		
	}
}
