package com.app.teste.sso.backend.model.response;

public class LoginAppResponse {

	private String email;
	private String nome;
	private String token;
	
	public LoginAppResponse(String email, String nome, String token) {
		super();
		this.email = email;
		this.nome = nome;
		this.token = token;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
}
