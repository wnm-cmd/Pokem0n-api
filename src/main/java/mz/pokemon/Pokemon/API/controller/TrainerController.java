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

import mz.pokemon.Pokemon.API.entity.Trainer;
import mz.pokemon.Pokemon.API.service.ITrainerService;

@RestController
@RequestMapping("/api/trainers")
@CrossOrigin(origins = "*")
public class TrainerController {
	@Autowired
	private ITrainerService tService;
	
	@GetMapping
	public List<Trainer> getAllTrainers() {
		return tService.findAllTrainers();
	}
	
	@GetMapping("/{id}")
	public Optional<Trainer> getTrainerById(@PathVariable Long id) {
		return tService.findTrainerById(id);
	}
	
	@PostMapping
	public Trainer createTrainer(@RequestBody Trainer trainer) {
		return tService.saveTrainer(trainer);
	}
	
	@PostMapping("/{id}/delete")
	public void deleteRegion(@PathVariable Long id) {
		tService.deleteTrainer(id);
	}
	
	@PostMapping("/delete")
	public void deleteRegion(@RequestBody Trainer trainer) {
		tService.deleteTrainer(trainer);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllTrainers() {
		tService.deleteAllTrainers();
	}
}