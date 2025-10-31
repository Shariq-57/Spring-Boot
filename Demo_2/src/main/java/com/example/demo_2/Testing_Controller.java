package com.example.demo_2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Testing_Controller {
	
	@RequestMapping("he")
	@ResponseBody
	public String hello() {
		return "Hello guy";
	}
	
	@RequestMapping("hii")
	@ResponseBody
	public String hii() {
		return "hii guys";
	}
}
