package com.br.andre.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.andre.model.Genero;

@Repository
public interface GeneroRepository extends JpaRepository<Genero, Long>{

	boolean existsByNome(String nome);
}
