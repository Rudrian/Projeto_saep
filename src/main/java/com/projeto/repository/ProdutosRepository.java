package com.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long>  {

}