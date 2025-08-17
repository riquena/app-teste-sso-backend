package com.app.teste.sso.backend.service;

import com.app.teste.sso.backend.model.response.LoginAppResponse;

public interface LoginAppService {

	public LoginAppResponse executeLoginApp(String email, String password);
}
