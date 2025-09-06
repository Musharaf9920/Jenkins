package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class JenkinsController {
	@GetMapping(value="/dott")//---> N Point
	public String a() {
		return "hello world";
	}
}

