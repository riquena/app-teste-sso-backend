package com.app.teste.sso.backend.repository.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.app.teste.sso.backend.model.LoginUserFakeModel;
import com.app.teste.sso.backend.model.response.LoginAppResponse;
import com.app.teste.sso.backend.repository.LoginAppRepository;

@Repository
public class LoginAppRepositoryImpl implements LoginAppRepository{

	@Override
	public LoginAppResponse loginWithEmailAndPassword(String email, String password) {
		List<LoginUserFakeModel> listUsers = getUsers();
		LoginUserFakeModel response = listUsers.stream()
				.filter(u -> email.equals(u.getEmail()) && password.equals(u.getPassword()))
				.findFirst()
				.orElseThrow();
				
		return new LoginAppResponse(response.getEmail(), response.getNome(), null);
	}

	private List<LoginUserFakeModel> getUsers() {
		List<LoginUserFakeModel> result = new ArrayList<>();
		result.add(new LoginUserFakeModel("jr.riquena@gmail.com", "Teste123", "Jose Riquena"));
		result.add(new LoginUserFakeModel("joao.silva@hotmail.com", "Teste@1234", "Joao Silva"));
		result.add(new LoginUserFakeModel("maria@empresateste.com", "Teste@123", "Maria"));
		result.add(new LoginUserFakeModel("renata@ig.com.br", "Teste1234", "Renata Souza"));
		return result;
	}

}
