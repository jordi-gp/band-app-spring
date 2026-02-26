package com.jordi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jordi.model.Disc;
import com.jordi.services.IDiscService;

@Controller
public class DiscController {
	@Autowired
	private IDiscService dService;
	
	@GetMapping("/RemoveDisc")
	public String removeBand(@RequestParam Integer id, Model model) {
		Boolean result = dService.removeDisc(id);
		
		if(result != null && result == true) {
			model.addAttribute("message", "Disco eliminado correctamente");
			return "redirect:/MenuDiscos";
		}
		
		model.addAttribute("message", "Error al eliminar el disco");
		return "redirect:/MenuDiscos";
	}
	
	@PostMapping("/AddDisc")
	public String addDisc(@ModelAttribute Disc d, Model model) {
		Disc result = dService.addDisc(d);
		
		if(result != null && result.getId() > 0) {
			model.addAttribute("message", "Disco añadido correctamente");
			return "redirect:/MenuDiscos";
		}
		
		model.addAttribute("message", "Error al crear el disco");
		return "redirect:/MenuDiscos";
	}
	
	@PostMapping("/UpdateDisc")
	public String updateDisc(@ModelAttribute Disc d, Model model) {
		Disc dUpdated = dService.updateDisc(d);
		
		if(dUpdated != null && dUpdated.getId() > 0) {
			model.addAttribute("message", "Disco actualizado correctamente");
			return "redirect:/MenuDiscos";
		}
		
		model.addAttribute("message", "Error al actualizar el disco");
		return "redirect:/MenuDiscos"; 
	}
}
