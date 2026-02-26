package com.jordi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jordi.model.Concert;

@Repository
public interface ConcertRepository extends JpaRepository<Concert, Integer> {
	@Query(value="SELECT * FROM concerts ORDER BY price ASC", nativeQuery=true)
	public List<Concert> findAllConcertsOrderedByPrice();
	public List<Concert> findAllByOrderByPriceAsc();
	
	@Query(value="SELECT * FROM concerts WHERE band_id=:id", nativeQuery=true)
	public List<Concert> findAllByBand(@Param("id") Integer id);
	public List<Concert> findAllByBandId(Integer id);

}
