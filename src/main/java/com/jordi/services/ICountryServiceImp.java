package com.jordi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jordi.model.Country;
import com.jordi.repository.CountryRepository;

@Service
public class ICountryServiceImp implements ICountryService {
	@Autowired
	private CountryRepository cRepository;

	@Override
	public List<Country> getAllCountries() {
		return cRepository.findAll();
	}

	@Override
	public Country getCountryById(Integer id) {
		/*
		 * Devuelve un valor opcional, puede devolver
		 * el país que se busca o uno vacío
		 */
		try {
			return cRepository.findById(id).orElse(new Country());
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Country addCountry(Country country) {
		try {
			if(country.getId()==0) {
				return cRepository.save(country);
			} else {
				return new Country();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Country updateCountry(Country country) {
		try {
			if(country.getId() > 0) {
				return cRepository.save(country);
			} else {
				return new Country();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Boolean removeCountry(Integer id) {
		try {
			cRepository.deleteById(id);
			Country c = getCountryById(id);
			
			if(c == null || c.getId() == 0) return true;
			else return false;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}	
	}
}
