package com.app.teste.sso.backend.repository;

import com.app.teste.sso.backend.model.response.LoginAppResponse;

public interface LoginAppRepository {

	public LoginAppResponse loginWithEmailAndPassword(String email, String password);
}
