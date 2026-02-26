package com.jordi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jordi.model.Band;
import com.jordi.model.Concert;
import com.jordi.model.Country;
import com.jordi.model.Disc;
import com.jordi.model.Genre;
import com.jordi.services.IBandService;
import com.jordi.services.IConcertService;
import com.jordi.services.ICountryService;
import com.jordi.services.IDiscService;
import com.jordi.services.IGenreService;

@Controller
public class MenuController {
	@Autowired
	private IBandService bService;
	
	@Autowired
	private ICountryService cService;
	
	@Autowired
	private IGenreService gService;
	
	@Autowired
	private IDiscService dService;
	
	@Autowired IConcertService conService;
	
	@GetMapping("/MenuBandas")
	public String menuBandas(Model model) {
		List<Band> bandList = bService.getAllBands();
		List<Genre> genreList = gService.getAllGenres();
		List<Country> countryList = cService.getAllCountries();

		model.addAttribute("origin", "create");
		model.addAttribute("b", new Band());
		model.addAttribute("countryList", countryList);
		model.addAttribute("genreList", genreList);
		model.addAttribute("bandList", bandList);
		
		return "home";
	}
	
	@GetMapping("/FrmActualizarBanda")
	public String actualizaBanda(@RequestParam Integer id, Model model) {
		Band tempBand = bService.getBandById(id);
		
		if(tempBand != null && tempBand.getId() > 0) {
			List<Genre> genreList = gService.getAllGenres();
			List<Country> countryList = cService.getAllCountries();
			
			model.addAttribute("origin", "update");
			model.addAttribute("b", tempBand);
			model.addAttribute("countryList", countryList);
			model.addAttribute("genreList", genreList);
			
			return "updateBand";
		} else {
			return "redirect:/MenuBandas";
		}
	}
	
	@GetMapping("/MenuDiscos")
	public String menuDiscos(Model model) {
		List<Band> bandList = bService.getAllBands();
		List<Disc> discList = dService.getAllDiscs();
		
		model.addAttribute("d", new Disc());
		model.addAttribute("discList", discList);
		model.addAttribute("bandList", bandList);
		
		return "discos";
	}
	
	@GetMapping("/FrmActualizarDisco")
	public String actualizaDisco(@RequestParam Integer id, Model model) {
		Disc tempDisc = dService.getDiscById(id);
		
		if(tempDisc != null && tempDisc.getId() > 0) {
			List<Band> bandList = bService.getAllBands();
			
			model.addAttribute("d", tempDisc);
			model.addAttribute("bandList", bandList);
			
			return "updateDisc";
		} else {
			return "redirect:/MenuBandas";
		}
	}
	
	@GetMapping("/MenuConciertos")
	public String menuConciertos(Model model) {
		List<Concert> concertList = conService.getAllConcerts();
		List<Band> bandList = bService.getAllBands();
		List<Country> countryList = cService.getAllCountries();
		
		model.addAttribute("con", new Concert());
		model.addAttribute("concertList", concertList);
		model.addAttribute("bandList", bandList);
		model.addAttribute("countryList", countryList);

		return "conciertos";
	}
	
	@GetMapping("/FrmActualizarConcierto")
	public String actualizarConcierto(@RequestParam Integer id, Model model) {
		Concert tempConcert = conService.getConcertById(id);
		
		if(tempConcert != null && tempConcert.getId() > 0) {
			List<Band> bandList = bService.getAllBands();
			List<Country> countryList = cService.getAllCountries();
			
			model.addAttribute("con", tempConcert);
			model.addAttribute("bandList", bandList);
			model.addAttribute("countryList", countryList);
			
			return "updateConcert";
		} else {
			return "redirect:/MenuConciertos";
		}	
	}
}
