package com.app.teste.sso.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.teste.sso.backend.model.request.LoginModelRequest;
import com.app.teste.sso.backend.model.response.LoginAppResponse;
import com.app.teste.sso.backend.service.LoginAppService;

@RestController
@RequestMapping("/login")
public class LoginController {

	@Autowired
	private LoginAppService loginAppService;
	
    @PostMapping
    public ResponseEntity<LoginAppResponse> loginApp(@RequestBody LoginModelRequest request) {
    	
    	LoginAppResponse response = loginAppService
    			.executeLoginApp(request.getEmail(), request.getPassword());
    	
        return ResponseEntity.ok(response);
    }
}
