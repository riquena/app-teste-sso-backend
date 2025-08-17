package com.app.teste.sso.backend.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.teste.sso.backend.model.response.LoginAppResponse;
import com.app.teste.sso.backend.repository.LoginAppRepository;
import com.app.teste.sso.backend.service.LoginAppService;
import com.app.teste.sso.backend.utils.JWTUtil;

@Service
public class LoginAppServiceImpl implements LoginAppService{

	@Autowired
	private LoginAppRepository loginAppRepository;
	
	@Autowired
	private JWTUtil jwtUtil;
	
	@Override
	public LoginAppResponse executeLoginApp(String email, String password) {
		LoginAppResponse userLogin = loginAppRepository.loginWithEmailAndPassword(email, password);
		userLogin.setToken(jwtUtil.generateJWT(userLogin.getEmail()));
		return userLogin;
	}

}
