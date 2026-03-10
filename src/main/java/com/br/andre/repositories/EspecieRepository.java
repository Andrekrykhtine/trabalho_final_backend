package com.br.andre.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.andre.model.Especie;

@Repository
public interface EspecieRepository extends JpaRepository<Especie, Long> {
	boolean existsByNome(String nome);
}
