
package com.cetpa;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController 
{
	@GetMapping("/hello-request")
	public String getHelloView() 
	{
		System.out.println("Request handler called.");
		return "hello";
	}

	@GetMapping("/hello-response")
	public ModelAndView getSayHelloView(String str) 
	{
		String responseText = "Hello, " + str;
		ModelAndView modelAndView = new ModelAndView("sayhello");
		modelAndView.addObject("message", responseText);
		return modelAndView;
	}
}
