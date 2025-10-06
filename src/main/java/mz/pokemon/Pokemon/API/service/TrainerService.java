package mz.pokemon.Pokemon.API.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mz.pokemon.Pokemon.API.entity.Trainer;
import mz.pokemon.Pokemon.API.repository.TrainerRepository;

@Service
public class TrainerService implements ITrainerService {
	@Autowired
	private TrainerRepository trainerRepository;
	
	@Override
	public List<Trainer> findAllTrainers() {
		return trainerRepository.findAll();
	};
	
	@Override
	public Trainer saveTrainer(Trainer Trainer) {
		return trainerRepository.save(Trainer);
	};
	
	@Override
	public Optional<Trainer> findTrainerById(Long id) {
		return trainerRepository.findById(id);
	};
	
	@Override
	public void deleteTrainer(Long id) {
		trainerRepository.deleteById(id);
	}
	
	@Override
	public void deleteTrainer(Trainer trainer) {
		trainerRepository.delete(trainer);
	};
	
	@Override
	public void deleteAllTrainers() {
		trainerRepository.deleteAll();
	}
}
