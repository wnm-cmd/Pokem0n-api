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

import mz.pokemon.Pokemon.API.entity.Region;
import mz.pokemon.Pokemon.API.service.IRegionService;

@RestController
@RequestMapping("/api/regions")
@CrossOrigin(origins = "*")
public class RegionController {
	@Autowired
	private IRegionService rService;
	
	@GetMapping
	public List<Region> getAllRegions() {
		return rService.findAllRegions();
	}
	
	@GetMapping("/{id}")
	public Optional<Region> getRegionById(@PathVariable Long id) {
		return rService.findRegionById(id);
	}
	
	@PostMapping()
	public Region createRegion(@RequestBody Region region) {
		rService.flush();
		return rService.saveRegion(region);
	}
	
	@PostMapping("/{id}/delete")
	public void deleteRegion(@PathVariable Long id) {
		rService.deleteRegion(id);
	}
	
	@PostMapping("/delete")
	public void deleteRegion(@RequestBody Region region) {
		rService.deleteRegion(region);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllRegions() {
		rService.deleteAllRegions();
	}
}
