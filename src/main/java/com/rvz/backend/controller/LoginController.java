package com.rvz.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.backend.model.LoginCredentials;
import com.rvz.backend.service.LoginService;

@RestController
@RequestMapping("/Batman/Login")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	@PostMapping
	public boolean checkCredentials( @RequestBody LoginCredentials credentials)
	{
		
		return loginService.checkCredentials(credentials) ;
	}
}
 