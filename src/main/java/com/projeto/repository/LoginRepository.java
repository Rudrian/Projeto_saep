package com.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
}

