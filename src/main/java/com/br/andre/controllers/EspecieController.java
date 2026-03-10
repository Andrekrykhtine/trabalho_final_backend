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

import com.br.andre.model.Especie;
import com.br.andre.services.EspecieService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Especies", description = "Gerenciamento de especies de plantas") 
@RestController
@RequestMapping(value = "/especies")
public class EspecieController {

    @Autowired
    private EspecieService service;

    @Operation(
			summary = "Listar Especies",
			description = "Lista todas as especies cadastradas na aplicação")
    @GetMapping
    public ResponseEntity<List<Especie>> listarEspecies() {
        return ResponseEntity.status(HttpStatus.OK).body(service.listarEspecie());
    }
    
    @Operation(
			summary = "Listar Especie pelo id",
			description = "Lista a especie especifica pelo id enviado")
	@GetMapping(value = "/{id}")
	public ResponseEntity<Especie> procurarEspeciePorId(@PathVariable Long id) {
		return ResponseEntity.status(200).body(service.buscarEspeciePorId(id));
	}
    @Operation(
			summary = "Cadastrar Especies",
			description = "Cadastra as especies na aplicação")
    @PostMapping
    public ResponseEntity<String> cadastrarEspecie(@RequestBody Especie especie) {
        String response = service.cadastrarEspecie(especie);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @Operation(
			summary = "Editar Especies",
			description = "Editar as especies na aplicação")
    @PutMapping(value = "/{id}")
    public ResponseEntity<String> editarEspecie(@PathVariable Long id, @RequestBody Especie especie){
    	String response = service.editarEspecie(id, especie);
    	return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @Operation(
			summary = "Deletar Especie por id",
			description = "Deleta a especie especifica na aplicação")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> excluirEspecie(@PathVariable Long id) {
    	String response = service.excluirEspecie(id);
    	return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}