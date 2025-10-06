package mz.pokemon.Pokemon.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import mz.pokemon.Pokemon.API.entity.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {

}
