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
public class CountryController {
	@Autowired
	private IBandService bService;
	
	@Autowired
	private IGenreService gService;
	
	@Autowired
	private ICountryService cService;
	
	@PostMapping("/AddCountryFrm")
	public String addCountryFrm(@ModelAttribute Band b, @RequestParam String origin, Model model) {
		model.addAttribute("origin", origin);
		model.addAttribute("b", b);
		return "newCountryFrm";
	}
	
	@PostMapping("/AddCountry")
	public String addCountry(
		@ModelAttribute Band b,
		@RequestParam String cName,
		@RequestParam String origin,
		Model model
	) {
		Country newCountry = new Country(0, cName);
		Country tempCountry = cService.addCountry(newCountry);
		
		b.setCountry(tempCountry);
			
		List<Genre> genreList = gService.getAllGenres();
		List<Country> countryList = cService.getAllCountries();
		
		model.addAttribute("b", b);
		model.addAttribute("countryList", countryList);
		model.addAttribute("genreList", genreList);
		
		if(origin.equals("create")) {
			List<Band> bandList = bService.getAllBands();
			model.addAttribute("bandList", bandList);
		}
		
		switch (origin) {
		case "create": return "home";
		case "update": return "updateBand";

		default:
			return "redirect:/MenuBandas";
		}
	}
}
