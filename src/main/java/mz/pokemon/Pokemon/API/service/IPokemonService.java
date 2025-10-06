package mz.pokemon.Pokemon.API.service;

import mz.pokemon.Pokemon.API.entity.Pokemon;

import java.util.List;
import java.util.Optional;

public interface IPokemonService {
	public List<Pokemon> findAllPokemons();
	public Pokemon savePokemon(Pokemon pokemon);
	public Optional<Pokemon> findPokemonById(Long id);
	public void deletePokemon(Long id);
	public void deletePokemon(Pokemon pokemon);
	public void deleteAllPokemons();
}
