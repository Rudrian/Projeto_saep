package com.projeto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.entity.Login;
import com.projeto.service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/login")
public class LoginController {
	
	private final LoginService loginService;
	
	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}
 
	// Query Method
	@GetMapping("/{id}")
	public ResponseEntity<Login> findById(@PathVariable Long id) {
		Login login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
 
	@GetMapping
	public ResponseEntity<List<Login>> getAllLogin() {
		List<Login> login = loginService.getAllLogin();
		return ResponseEntity.ok(login);
	}
 
	@PostMapping("/")
	public ResponseEntity<Login> criarLogin(@RequestBody @Valid Login login) {
		Login criarLogin = loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarLogin);
	}
 
	@PutMapping("/{id}")
	public ResponseEntity<Login> updateLogin(@PathVariable Long id, @RequestBody @Valid Login login) {
		Login updatedLogin = loginService.updateLogin(id, login);
		if (updatedLogin != null) {
			return ResponseEntity.ok(updatedLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
 
	@DeleteMapping("/{id}")
	public ResponseEntity<Login> deleteLogin(@PathVariable Long id) {
		boolean deleted = loginService.deleteLogin(id);
		if (deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}

