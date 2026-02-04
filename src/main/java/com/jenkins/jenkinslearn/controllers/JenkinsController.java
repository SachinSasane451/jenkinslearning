package com.jenkins.jenkinslearn.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class JenkinsController {

	@GetMapping("/getjenkins")
	public String get() {
		return "Learning CiCd";
	}
	
	
	
}
