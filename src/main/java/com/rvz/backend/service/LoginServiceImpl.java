package com.rvz.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.backend.model.LoginCredentials;
import com.rvz.backend.repository.LoginRepo;

@Service
public class LoginServiceImpl implements LoginService {

	@Autowired
	private LoginRepo lRepo;
	@Override
	public boolean checkCredentials(LoginCredentials credentials) {
		
		String userName=credentials.getUserName();
		String password=credentials.getPassword();
		System.out.println(userName + password);
		LoginCredentials cre=lRepo.findByUserNameAndPassword(userName,password);
		if(cre!=null)
		{
		return true;	
		}
		else
		{
		return false;
		}
	}

}
