package mz.pokemon.Pokemon.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import mz.pokemon.Pokemon.API.entity.Region;

public interface RegionRepository extends JpaRepository<Region, Long> {

}
