package com.eya.films.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 

@Data
@NoArgsConstructor 
@AllArgsConstructor 
@Entity
public class Genre {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idGen;
	private String nomGen;
	private  String descriptionGen;
	
	@JsonIgnore 
	@OneToMany(mappedBy = "genre") 
	private List<Film> films;
	
	public Genre() {
		super();
	}
	public Long getIdGen() {
		return idGen;
	}
	public void setIdGen(Long idGen) {
		this.idGen = idGen;
	}
	public String getNomGen() {
		return nomGen;
	}
	public void setNomGen(String nomGen) {
		this.nomGen = nomGen;
	}
	public String getDescriptionGen() {
		return descriptionGen;
	}
	public void setDescriptionGen(String descriptionGen) {
		this.descriptionGen = descriptionGen;
	}
	public List<Film> getFilms() {
		return films;
	}
	public void setFilms(List<Film> films) {
		this.films = films;
	}
	
	
	
}
