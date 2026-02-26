package com.jordi.services;

import java.util.List;

import com.jordi.model.Concert;

public interface IConcertService {
	abstract List<Concert> getAllConcerts();
	
	abstract List<Concert> getAllConcertsByBand(Integer id);
	
	abstract Concert getConcertById(Integer id);
	
	abstract Concert addConcert(Concert concert);
	
	abstract Concert updateConcert(Concert concert);
	
	abstract Boolean removeConcert(Integer id);
}
