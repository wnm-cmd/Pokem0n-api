package mz.pokemon.Pokemon.API.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Trainer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private int nivel;
	private String url_imagen;
	@ManyToOne()
	private Region aldea;
	@OneToMany(mappedBy="id")
	private Set<Pokemon> pokemons;
	
	public Trainer() {
		super();
	}
	
	public Trainer(String nombre, int nivel, String url_imagen) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.url_imagen = url_imagen;
	}
	
	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public String getUrl_imagen() {
		return url_imagen;
	}

	public void setUrl_imagen(String url_imagen) {
		this.url_imagen = url_imagen;
	}
	
}
