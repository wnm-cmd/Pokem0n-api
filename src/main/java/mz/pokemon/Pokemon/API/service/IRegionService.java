package mz.pokemon.Pokemon.API.service;

import mz.pokemon.Pokemon.API.entity.Region;
import java.util.List;
import java.util.Optional;

public interface IRegionService {
	public List<Region> findAllRegions();
	public Region saveRegion(Region region);
	public Optional<Region> findRegionById(Long id);
	public void deleteRegion(Long id);
	public void deleteRegion(Region region);
	public void deleteAllRegions();
	public void flush();
}
