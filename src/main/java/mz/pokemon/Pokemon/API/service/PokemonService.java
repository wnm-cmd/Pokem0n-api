package mz.pokemon.Pokemon.API.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mz.pokemon.Pokemon.API.entity.Pokemon;
import mz.pokemon.Pokemon.API.repository.PokemonRepository;

@Service
public class PokemonService implements IPokemonService {
	@Autowired
	private PokemonRepository pokemonRepository;
	
	@Override
	public List<Pokemon> findAllPokemons() {
		return pokemonRepository.findAll();
	};
	
	@Override
	public Pokemon savePokemon(Pokemon pokemon) {
		return pokemonRepository.save(pokemon);
	};
	
	@Override
	public Optional<Pokemon> findPokemonById(Long id) {
		return pokemonRepository.findById(id);
	};
	
	@Override
	public void deletePokemon(Long id) {
		pokemonRepository.deleteById(id);
	}
	
	@Override
	public void deletePokemon(Pokemon pokemon) {
		pokemonRepository.delete(pokemon);
	};
	
	@Override
	public void deleteAllPokemons() {
		pokemonRepository.deleteAll();
	}
}
