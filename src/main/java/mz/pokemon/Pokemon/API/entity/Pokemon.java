package mz.pokemon.Pokemon.API.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Pokemon {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private String tipo;
	private Double vidaBase;
	private int nivel;
	private Double ataqueBase;
	private String urlImagen;
	@ManyToOne()
	private Trainer trainer;
	
	public Pokemon() {
		super();
	}

	public Pokemon(String nombre, String tipo, Double vidaBase, int nivel, Double ataqueBase, String urlImagen, Trainer trainer) {
		super();
		this.nombre = nombre;
		this.tipo = tipo;
		this.vidaBase = vidaBase;
		this.nivel = nivel;
		this.ataqueBase = ataqueBase;
		this.urlImagen = urlImagen;
		this.trainer = trainer;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Double getVidaBase() {
		return vidaBase;
	}

	public void setVidaBase(Double vidaBase) {
		this.vidaBase = vidaBase;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	public Double getAtaqueBase() {
		return ataqueBase;
	}

	public void setAtaqueBase(Double ataqueBase) {
		this.ataqueBase = ataqueBase;
	}

	public String getUrlImagen() {
		return urlImagen;
	}

	public void setUrlImagen(String urlImagen) {
		this.urlImagen = urlImagen;
	}

	public Trainer getTrainer() {
		return trainer;
	}

	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}

	public Long getId() {
		return id;
	}
	
	public Double getHealth() {
		return vidaBase;// + vidaBase * 0.3 * (nivel * 0.3);
	}
	
	public Double getAttack() {
		return ataqueBase;// + ataqueBase * 0.3 * (nivel * 0.3);
	}
}
