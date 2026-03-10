package com.br.andre.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Especie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "Nome_Cientifico", nullable = false, length = 100)
	private String nome;
	@Column(name = "Nome_Popular", nullable = false, length = 100)
	private String nome_popular;
	@Column(name = "Porte_Especie", nullable = false, length = 100)
	private String porte;
	
	@ManyToOne
	@JoinColumn(name= "genero_id", nullable=false)
	@JsonBackReference
	private Genero genero;
	
	public Especie() {
	}

	public Especie(Long id, String nome, String nome_popular, String porte, Genero genero) {
		this.id = id;
		this.nome = nome;
		this.nome_popular = nome_popular;
		this.porte = porte;
		this.genero = genero;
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

	public String getNome_popular() {
		return nome_popular;
	}

	public void setNome_popular(String nome_popular) {
		this.nome_popular = nome_popular;
	}

	public String getPorte() {
		return porte;
	}

	public void setPorte(String porte) {
		this.porte = porte;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}
	
}
