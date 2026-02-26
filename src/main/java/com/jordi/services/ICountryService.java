package com.jordi.services;

import java.util.List;

import com.jordi.model.Country;

public interface ICountryService {
	abstract List<Country> getAllCountries();
	
	abstract Country getCountryById(Integer id);
	
	abstract Country addCountry(Country country);
	
	abstract Country updateCountry(Country country);
	
	abstract Boolean removeCountry(Integer id);
}
