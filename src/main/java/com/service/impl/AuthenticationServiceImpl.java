package com.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Authentication;
import com.repository.AuthenticationRepository;
import com.service.AuthenticationService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
	
	@Autowired
	private AuthenticationRepository authenticationRepository;

	@Override
	public Boolean authenticate(String username, String password){
		Authentication auth = authenticationRepository.findByUsernameAndPassword(username,password);
		if(auth == null){
			return false;
		}else{
			return true;
		}
	}



}
