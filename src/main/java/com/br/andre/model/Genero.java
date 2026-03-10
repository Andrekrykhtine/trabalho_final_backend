package com.br.andre.model;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Genero")
public class Genero {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "Nome_Genero", nullable = false, length = 100)
	private String nome;
	@Column(name = "Caracteristica_Geral", nullable = false, length = 1000)
	private String caracteristica_geral;
	@Column(name = "Caracteristica_Floral", nullable = false, length = 1000)
	private String  caracteristiaca_floral;
	
	@OneToMany(mappedBy = "genero")
	@JsonManagedReference
	private Set<Especie> especie;
	
	public Genero() { }

	public Genero(Long id, String nome, String caracteristica_geral, String caracteristiaca_floral,
			Set<Especie> especie) {
		this.id = id;
		this.nome = nome;
		this.caracteristica_geral = caracteristica_geral;
		this.caracteristiaca_floral = caracteristiaca_floral;
		this.especie = especie;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCaracteristica_geral() {
		return caracteristica_geral;
	}

	public void setCaracteristica_geral(String caracteristica_geral) {
		this.caracteristica_geral = caracteristica_geral;
	}

	public String getCaracteristiaca_floral() {
		return caracteristiaca_floral;
	}

	public void setCaracteristiaca_floral(String caracteristiaca_floral) {
		this.caracteristiaca_floral = caracteristiaca_floral;
	}

	public Set<Especie> getEspecie() {
		return especie;
	}

	public void setEspecie(Set<Especie> especie) {
		this.especie = especie;
	} 
}
