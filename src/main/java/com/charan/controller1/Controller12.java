package com.charan.controller1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller12 {
	
	@RequestMapping("/h1")
	public String test()
	{
		return "java application developement";
	}

	@RequestMapping("/h2")
	public String test2()
	{
		return "java application developement";
	}
	
	@RequestMapping("h3")
	public String test3()
	{
		return "java application developement";
	}

	@RequestMapping("/h4")
	public String test4()
	{
		return "java application developement";
	}
	@RequestMapping("/h5")
	public String test5()
	{
		return "java application developement";
	}
}