package com.jordi.services;

import java.util.List;

import com.jordi.model.Band;


public interface IBandService {
	abstract List<Band> getAllBands();
	
	abstract Band getBandById(Integer id);
	
	abstract Band addBand(Band band);
	
	abstract Band updateBand(Band band);
	
	abstract Boolean removeBand(Integer id);
}
