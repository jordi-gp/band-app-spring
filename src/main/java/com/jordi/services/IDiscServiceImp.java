package com.jordi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jordi.model.Disc;
import com.jordi.repository.DiscRepository;

@Service
public class IDiscServiceImp implements IDiscService {
	@Autowired
	private DiscRepository dRepository;

	@Override
	public List<Disc> getAllDiscs() {
		try {
			return dRepository.findAll();
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Disc> getAllDiscsByBand(Integer id) {
		try {
			return dRepository.findAllByBand(id);
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Disc> findAllDiscsOrderedByPrice() {
		try {
			return dRepository.findAllByOrderByPriceAsc();
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	@Override
	public Disc getDiscById(Integer id) {
		try {
			return dRepository.findById(id).orElse(new Disc());
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Disc addDisc(Disc disc) {
		try {
			if(disc.getId() == 0) {
				return dRepository.save(disc);
			} else {
				return new Disc();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Disc updateDisc(Disc disc) {
		try {
			if(disc.getId() > 0) {
				return dRepository.save(disc);
			} else {
				return new Disc();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Boolean removeDisc(Integer id) {
		try {
			dRepository.deleteById(id);
			Disc d = getDiscById(id);
			
			if(d == null || d.getId() == 0) return true;
			else return false;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
