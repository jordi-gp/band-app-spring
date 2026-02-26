package com.jordi.services;

import com.jordi.model.Genre;
import java.util.List;

public interface IGenreService {
	abstract List<Genre> getAllGenres();
	
	abstract Genre getGenreById(Integer id);
	
	abstract Genre addGenre(Genre genre);
	
	abstract Genre updateGenre(Genre genre);
	
	abstract Boolean removeGenre(Integer id);
}
