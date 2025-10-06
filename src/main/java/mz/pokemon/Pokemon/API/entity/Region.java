package mz.pokemon.Pokemon.API.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Region {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private String urlImagen;
	@OneToMany(mappedBy="id")
	private Set<Trainer> trainers;
	
	public Region() {
		super();
	}
	
	public Region(String nombre, String url_imagen, Set<Trainer> trainers) {
		super();
		this.nombre = nombre;
		this.urlImagen = url_imagen;
		this.trainers = trainers;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Set<Trainer> getTrainers() {
		return trainers;
	}

	public void setTrainers(Set<Trainer> trainers) {
		this.trainers = trainers;
	}

	public String getUrl_imagen() {
		return urlImagen;
	}

	public void setUrl_imagen(String url_imagen) {
		this.urlImagen = url_imagen;
	}

	public Long getId() {
		return id;
	}
	
}
