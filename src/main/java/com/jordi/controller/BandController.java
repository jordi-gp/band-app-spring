package com.jordi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.jordi.model.Band;
import com.jordi.services.IBandService;

@Controller
public class BandController {
	@Autowired
	private IBandService bService;
	
	@GetMapping("/RemoveBand")
	public String removeBand(@RequestParam Integer id, Model model) {
		Boolean result = bService.removeBand(id);
		
		if(result != null && result == true) {
			model.addAttribute("message", "Banda eliminada correctamente");
			return "redirect:/MenuBandas";
		}
		
		model.addAttribute("message", "Error al eliminar la banda vuelva a intentarlo");
		return "redirect:/MenuBandas";
	}
	
	@PostMapping("/AddBand")
	public String addBand(@ModelAttribute Band b, Model model) {
		Band result = bService.addBand(b);
		
		if(result != null && b.getId() > 0) {
			model.addAttribute("message", "Banda agregada correctamente");
			return "redirect:/MenuBandas";
		}
		
		model.addAttribute("message", "Error al crear banda");
		return "redirect:/MenuBandas";
	}
	
	@PostMapping("/UpdateBand")
	public String updateBand(@ModelAttribute Band b, Model model) {
		Band bUpdated = bService.updateBand(b);
		
		if(bUpdated != null && bUpdated.getId() > 0) {
			return "redirect:/MenuBandas";
		}
				
		return "redirect:/MenuBandas";
	}
}
