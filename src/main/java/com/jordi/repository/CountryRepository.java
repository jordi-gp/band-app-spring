package com.jordi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jordi.model.Country;

@Repository
public interface CountryRepository extends JpaRepository<Country, Integer>{
	
}
