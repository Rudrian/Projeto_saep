package com.projeto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.entity.Login;
import com.projeto.repository.LoginRepository;

@Service
public class LoginService {
 
	@Autowired
	private LoginRepository loginRepository;

	    public LoginService(LoginRepository loginRepository) {
	        this.loginRepository = loginRepository;
	    }
 
	    public List<Login> getAllLogin() {
	        return loginRepository.findAll();
	    }
 
	    public Login getLoginById(Long id) {
	        Optional<Login> Login = loginRepository.findById(id);
	        return Login.orElse(null);
	    }
	    public Login salvarLogin(Login login) {
	        return loginRepository.save(login);
	    }
 
	    public Login updateLogin(Long id, Login updatedLogin) {
	        Optional<Login> existingLogin = loginRepository.findById(id);
	        if (existingLogin.isPresent()) {
	            updatedLogin.setId(id);
	            return loginRepository.save(updatedLogin);
	        }
	        return null;
	    }
 
	    public boolean deleteLogin(Long id) {
	        Optional<Login> existingLogin = loginRepository.findById(id);
	        if (existingLogin.isPresent()) {
	        	loginRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}