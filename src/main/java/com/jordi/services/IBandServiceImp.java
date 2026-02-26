package com.jordi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jordi.model.Band;
import com.jordi.repository.BandRepository;

@Service
public class IBandServiceImp implements IBandService {
	@Autowired
	private BandRepository bRepository;

	@Override
	public List<Band> getAllBands() {
		return bRepository.findAll();
	}

	@Override
	public Band getBandById(Integer id) {		
		try {
			return bRepository.findById(id).orElse(new Band());
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Band addBand(Band band) {
		try {
			if(band.getId() == 0) {
				return bRepository.save(band);
			} else {
				return new Band();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Band updateBand(Band band) {
		try {
			if(band.getId() > 0) {
				return bRepository.save(band);
			} else {
				return new Band();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Boolean removeBand(Integer id) {
		try {
			bRepository.deleteById(id);
			Band b = getBandById(id);
			
			if(b == null || b.getId() == 0) return true;
			else return false;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
