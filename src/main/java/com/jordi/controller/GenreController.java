package com.jordi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jordi.model.Band;
import com.jordi.model.Country;
import com.jordi.model.Genre;
import com.jordi.services.IBandService;
import com.jordi.services.ICountryService;
import com.jordi.services.IGenreService;

@Controller
public class GenreController {
	@Autowired
	private IBandService bService;
	
	@Autowired
	private IGenreService gService;
	
	@Autowired
	private ICountryService cService;

	@PostMapping("/AddGenreFrm")
	public String addGenreFrm(@ModelAttribute Band b, @RequestParam String origin, Model model) {
		model.addAttribute("b", b);
		model.addAttribute("origin", origin);
		return "newGenreFrm";
	}
	
	@PostMapping("/AddGenre")
	public String addGenre(
		@ModelAttribute Band b,
		@RequestParam String gName,
		@RequestParam String origin,
		Model model
	) {
		Genre newGenre = new Genre(0, gName);
		Genre tempGenre = gService.addGenre(newGenre);
		
		System.out.println("ORIGEN DE VENIDA -> " + origin);
		
		b.setGenre(tempGenre);
		
		List<Band> bandList = bService.getAllBands();
		List<Genre> genreList = gService.getAllGenres();
		List<Country> countryList = cService.getAllCountries();
		
		model.addAttribute("b", b);
		model.addAttribute("countryList", countryList);
		model.addAttribute("genreList", genreList);
		model.addAttribute("bandList", bandList);
		
		switch(origin) {
		case "create": return "home";
		case "update": return "updateBand";
		
		default: return "redirect:/MenuBandas";
		}
	}
}
