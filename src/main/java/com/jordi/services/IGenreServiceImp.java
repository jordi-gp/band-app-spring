package com.jordi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jordi.model.Genre;
import com.jordi.repository.GenreRepository;

@Service
public class IGenreServiceImp implements IGenreService {
	@Autowired
	private GenreRepository gRepository;
	
	@Override
	public List<Genre> getAllGenres() {
		return gRepository.findAll();
	}

	@Override
	public Genre getGenreById(Integer id) {
		try {
			return gRepository.findById(id).orElse(new Genre());
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Genre addGenre(Genre genre) {
		try {
			if(genre.getId()==0) {
				return gRepository.save(genre);
			} else {
				return new Genre();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Genre updateGenre(Genre genre) {
		try {
			if(genre.getId() > 0) {
				return gRepository.save(genre);
			} else {
				return new Genre();
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;	
		}
	}

	@Override
	public Boolean removeGenre(Integer id) {
		try {
			gRepository.deleteById(id);
			Genre g = getGenreById(id);
			
			if(g == null || g.getId() == 0) return true;
			else return false;
		} catch(Exception e) {
			e.printStackTrace();
			return null;	
		}
	}
}
