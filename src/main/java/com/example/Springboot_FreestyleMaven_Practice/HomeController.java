package com.example.Springboot_FreestyleMaven_Practice;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@RequestMapping("/freemaven")
	public String freemaven() {
		return "Hello FreestyleMaven Practice";
	}

}
