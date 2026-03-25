package com.springboot.mvc.umer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

//Marks this class as a Spring MVC Controller
@Controller
public class PageController {

    // A simple message string to display on the main page
	String message = "Lab Exercise 3 - About Myself";

    // Handles requests to the root URL "/"
	@RequestMapping("/")
	public ModelAndView index() {		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("index");   // points to index.html page
		mav.addObject("myMessage", message);	  // sends data to the view
		return mav;
	}

    // Handles requests to "/profile"
	@RequestMapping("/profile")
	public ModelAndView profilePage() {		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("profilepage");   // opens profilepage.html
		return mav;
	}
	
    // Handles requests to "/contact"
	@RequestMapping("/contact")
	public ModelAndView contactPage() {		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("contactpage");   // opens contactpage.html
		return mav;
	}

	
	/*
	 * @RequestMapping("/welcome") public ModelAndView printMessage(
	 * 
	 * @RequestParam(value = "name", required = false, defaultValue = "Hi") String
	 * name) {
	 * 
	 * ModelAndView mav = new ModelAndView(); mav.setViewName("profilepage");
	 * mav.addObject("empMessage", message); mav.addObject("empName", name);
	 * 
	 * return mav; }
	 */

}
