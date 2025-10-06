package mz.pokemon.Pokemon.API.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mz.pokemon.Pokemon.API.entity.Region;
import mz.pokemon.Pokemon.API.repository.RegionRepository;

@Service
public class RegionService implements IRegionService {
	@Autowired
	private RegionRepository regionRepository;
	
	@Override
	public List<Region> findAllRegions() {
		return regionRepository.findAll();
	};
	
	@Override
	public Region saveRegion(Region region) {
		return regionRepository.save(region);
	};
	
	@Override
	public Optional<Region> findRegionById(Long id) {
		return regionRepository.findById(id);
	};
	
	@Override
	public void deleteRegion(Long id) {
		regionRepository.deleteById(id);
	}
	
	@Override
	public void deleteRegion(Region region) {
		regionRepository.delete(region);
	};
	
	@Override
	public void deleteAllRegions() {
		regionRepository.deleteAll();
	}
	
	@Override
	public void flush() {
		regionRepository.flush();
	}
}
