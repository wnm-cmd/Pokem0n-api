package mz.pokemon.Pokemon.API.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mz.pokemon.Pokemon.API.entity.Pokemon;
import mz.pokemon.Pokemon.API.service.IPokemonService;

@RestController
@RequestMapping("/api/pokemons")
@CrossOrigin(origins = "*")
public class PokemonController {
	@Autowired
	private IPokemonService pService;
	
	@GetMapping
	public List<Pokemon> getAllPokemons() {
		return pService.findAllPokemons();
	}
	
	@GetMapping("/{id}")
	public Optional<Pokemon> getPokemonById(@PathVariable Long id) {
		return pService.findPokemonById(id);
	}
	
	@PostMapping
	public Pokemon createPokemon(@RequestBody Pokemon pokemon) {
		return pService.savePokemon(pokemon);
	}
	
	@PostMapping("/{id}/delete")
	public void deletePokemon(@PathVariable Long id) {
		pService.deletePokemon(id);
	}
	
	@PostMapping("/delete")
	public void deletePokemon(@RequestBody Pokemon pokemon) {
		pService.deletePokemon(pokemon);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllPokemons() {
		pService.deleteAllPokemons();
	}
}
