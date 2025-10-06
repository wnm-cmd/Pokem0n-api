package mz.pokemon.Pokemon.API.service;

import mz.pokemon.Pokemon.API.entity.Trainer;
import java.util.List;
import java.util.Optional;

public interface ITrainerService {
	public List<Trainer> findAllTrainers();
	public Trainer saveTrainer(Trainer trainer);
	public Optional<Trainer> findTrainerById(Long id);
	public void deleteTrainer(Long id);
	public void deleteTrainer(Trainer trainer);
	public void deleteAllTrainers();
}
