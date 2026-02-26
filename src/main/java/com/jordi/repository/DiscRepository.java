package com.jordi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jordi.model.Disc;

@Repository
public interface DiscRepository extends JpaRepository<Disc, Integer> {
	//Forma 1 de hacer una consulta personalizada
	@Query(value="SELECT * FROM discs ORDER BY price ASC", nativeQuery=true)
	public List<Disc> findAllDiscsOrderedByPrice();
	//Forma 2 de hacer una consulta personalizada
	public List<Disc> findAllByOrderByPriceAsc();
	
	@Query(value="SELECT * FROM discs WHERE band_id=:id", nativeQuery=true)
	public List<Disc> findAllByBand(@Param("id") Integer id);
	public List<Disc> findAllByBandId(Integer id);
}
