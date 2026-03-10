package com.br.andre.controllers;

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

import com.br.andre.model.Genero;
import com.br.andre.services.GeneroService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping(value="generos")
@Tag (name = "Gêneros", description = "Gêrenciamento de gêneros de plantas")
public class GeneroController {
	
	@Autowired
	private GeneroService service;
	@Operation(
				summary = "Listar Generos",
				description = "Lista todas os generos cadastrados na aplicação")
	@GetMapping
	public ResponseEntity<List<Genero>>listarGenero(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listarGenero());	
	}
	
    @Operation(
			summary = "Listar Genero pelo id",
			description = "Lista o genero especifico pelo id enviado")
	@GetMapping(value = "/{id}")
	public ResponseEntity<Genero> procurarEspeciePorId(@PathVariable Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.buscarGeneroPorId(id));
	}
    
	@Operation(
			summary = "Cadastrar Genero",
			description = "Cadastra o Genero na aplicação")
	@PostMapping
	public ResponseEntity<String>cadastrarGenero(@RequestBody Genero genero) {
		String response = service.cadastrarGenero(genero);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
   @Operation(
			summary = "Editar generos",
			description = "Editar os generos na aplicação")
    @PutMapping(value = "/{id}")
    public ResponseEntity<String> editarGenero(@PathVariable Long id, @RequestBody Genero genero){
    	String response = service.editarGenero(id, genero);
    	return ResponseEntity.status(HttpStatus.OK).body(response);
    }	
   @Operation(
			summary = "Cadastrar Especies",
			description = "Cadastra as especies na aplicação")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> excluirGenero(@PathVariable Long id) {
    	String response = service.excluirGenero(id);
    	return ResponseEntity.status(HttpStatus.OK).body(response);
    }
   
}
