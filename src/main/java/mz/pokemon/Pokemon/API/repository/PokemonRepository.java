package mz.pokemon.Pokemon.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import mz.pokemon.Pokemon.API.entity.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

}
