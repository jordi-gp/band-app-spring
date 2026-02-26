package com.jordi.services;

import java.util.List;

import com.jordi.model.Disc;

public interface IDiscService {
	abstract List<Disc> getAllDiscs();
	
	abstract List<Disc> getAllDiscsByBand(Integer id);
	
	abstract List<Disc> findAllDiscsOrderedByPrice();
	
	abstract Disc getDiscById(Integer id);
	
	abstract Disc addDisc(Disc disc);
	
	abstract Disc updateDisc(Disc disc);
	
	abstract Boolean removeDisc(Integer id);
}
