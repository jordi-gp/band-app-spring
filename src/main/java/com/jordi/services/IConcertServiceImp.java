package com.jordi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jordi.model.Concert;
import com.jordi.repository.ConcertRepository;


@Service
public class IConcertServiceImp implements IConcertService {
	@Autowired
	private ConcertRepository cRepository;

	@Override
	public List<Concert> getAllConcerts() {
		try {
			return cRepository.findAll();
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Concert> getAllConcertsByBand(Integer id) {
		try {
			return cRepository.findAllByBandId(id);
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Concert getConcertById(Integer id) {
		try {
			return cRepository.findById(id).orElse(new Concert());
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Concert addConcert(Concert concert) {
		try {
			if(concert.getId() == 0) return cRepository.save(concert);
			else return new Concert();
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Concert updateConcert(Concert concert) {
		try {
			if(concert.getId() > 0 ) return cRepository.save(concert);
			else return new Concert();
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Boolean removeConcert(Integer id) {
		try {
			cRepository.deleteById(id);
			Concert c = getConcertById(id);
			
			if(c == null || c.getId() == 0) return true;
			else return false;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
}
