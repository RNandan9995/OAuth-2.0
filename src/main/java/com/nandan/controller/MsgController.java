package com.nandan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgController {

	@GetMapping("/")
	public String greetMsg() {
		return "Good Evening..! Welcome to my OAuth";
	}
	
}
