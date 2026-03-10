package com.br.andre.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.andre.exeption.GeneroNaoEncontradoException;
import com.br.andre.exeption.JaExistenteException;
import com.br.andre.exeption.NaoEncontradoException;
import com.br.andre.model.Especie;
import com.br.andre.repositories.EspecieRepository;
import com.br.andre.repositories.GeneroRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class EspecieService {

	@Autowired
	private EspecieRepository repository;
	@Autowired
	private GeneroRepository generoRepository;
	
	public List<Especie> listarEspecie(){
		return repository.findAll();
	}	
	
	public Especie buscarEspeciePorId(Long id) {
		return repository.findById(id).orElseThrow( ()-> new NaoEncontradoException("ID inválido! Espécie não encontrada!"));
	}	

	public String cadastrarEspecie(Especie especie) {
	    
	    validarCamposObrigatorios(especie);
	    

	    if(repository.existsByNome(especie.getNome())) {
	        throw new JaExistenteException("Já existe esse nome de especie: " + especie.getNome());
	    }
	    
	    Long generoId = especie.getGenero() != null ? especie.getGenero().getId() : null;
	    if (generoId == null || !generoRepository.existsById(generoId)) {
	        throw new GeneroNaoEncontradoException("Gênero com ID " + generoId + " não encontrado!");
	    }
	    
	    repository.save(especie);
	    return "Especie salva!!!";
	}

	private void validarCamposObrigatorios(Especie especie) {
	    if (isNullOrBlank(especie.getNome())) {
	        throw new IllegalArgumentException("Nome científico é obrigatório!");
	    }
	    if (isNullOrBlank(especie.getNome_popular())) {
	        throw new IllegalArgumentException("Nome popular é obrigatório!");
	    }
	    if (isNullOrBlank(especie.getPorte())) {
	        throw new IllegalArgumentException("Porte é obrigatório!");
	    }
	    if (especie.getGenero() == null) {
	        throw new IllegalArgumentException("Gênero é obrigatório!");
	    }
	}

	private boolean isNullOrBlank(String str) {
	    return str == null || str.trim().isEmpty();
	}
	
	public String editarEspecie(Long id, Especie especie) {
		Especie response = buscarEspeciePorId(id);
		if (especie.getNome() !=null) {
			if(!especie.getNome().equals(response.getNome())&& repository.existsByNome(especie.getNome())){
				throw new JaExistenteException("Já exite esse nome de Espécie: " + especie.getNome());
			}
			response.setNome(especie.getNome());
		}
		if (especie.getNome_popular() !=null) {
			response.setNome_popular(especie.getNome_popular());
		}	
		if (especie.getPorte() !=null) {
			especie.setPorte(especie.getPorte());
		}
	    if (especie.getGenero() == null || especie.getGenero().getId() == null) {
	        throw new GeneroNaoEncontradoException("Gênero é obrigatório e deve ter ID válido!");
	    }
	    
	    if (!generoRepository.existsById(especie.getGenero().getId())) {
	        throw new GeneroNaoEncontradoException("Gênero com ID " + especie.getGenero().getId() + " não encontrado!");
	    }
		repository.save(response);
		return "Espécie editada com sucesso";
	}
	
	public String excluirEspecie(Long id) {
		Especie response = buscarEspeciePorId(id);
		repository.delete(response);
		return "Espécie excluída com sucesso!";
	}
}


