package com.br.andre.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.andre.exeption.JaExistenteException;
import com.br.andre.exeption.NaoEncontradoException;
import com.br.andre.model.Genero;
import com.br.andre.repositories.GeneroRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class GeneroService {

	@Autowired
	private GeneroRepository repository;
	
	public List<Genero> listarGenero(){
		return repository.findAll();
	}
	
	public Genero buscarGeneroPorId(Long id) {
		return repository.findById(id).orElseThrow( ()-> new NaoEncontradoException("ID inválido! Gênero não encontrado!"));
	}
	
	public String cadastrarGenero(Genero genero){
		
		validarCamposObrigatorios(genero);
		
		if(repository.existsByNome(genero.getNome())) {
			throw new JaExistenteException("Já exite esse nome de gênero: " + genero.getNome());
		}
		repository.save(genero);
		return "Genero salvo!!!";
	}
	
	private void validarCamposObrigatorios(Genero genero) {
		  if (isNullOrBlank(genero.getNome())) {
		        throw new IllegalArgumentException("Nome científico é obrigatório!");
		    }
		    if (isNullOrBlank(genero.getCaracteristiaca_floral())) {
		        throw new IllegalArgumentException("Nome popular é obrigatório!");
		    }
		    if (isNullOrBlank(genero.getCaracteristica_geral())) {
		        throw new IllegalArgumentException("Porte é obrigatório!");
		    }
		  
		}
	
	private boolean isNullOrBlank(String str) {
		return str == null || str.trim().isEmpty();
	}
	
	public String editarGenero(Long id, Genero genero) {
		Genero response = buscarGeneroPorId(id);
		if (genero.getNome() !=null) {
			if(!genero.getNome().equals(response.getNome())&& repository.existsByNome(genero.getNome())){
				throw new JaExistenteException("Já exite esse nome de gênero: " + genero.getNome());
			}
			response.setNome(genero.getNome());
		}
		if (genero.getCaracteristica_geral() !=null) {
			response.setCaracteristica_geral(genero.getCaracteristica_geral());
		}	
		if (genero.getCaracteristiaca_floral() !=null) {
			genero.setCaracteristiaca_floral(genero.getCaracteristiaca_floral());
		}
		
		repository.save(response);
		return "Genero editado com sucesso";
	}
	
	public String excluirGenero(Long id) {
		Genero response = buscarGeneroPorId(id);
		repository.delete(response);
		return "Genero excluído com sucesso!";
	}
	
}