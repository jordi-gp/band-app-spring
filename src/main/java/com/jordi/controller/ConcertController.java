package com.jordi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.jordi.model.Concert;
import com.jordi.services.IConcertService;

@Controller
public class ConcertController {
	@Autowired
	private IConcertService conService;
	
	@PostMapping("/AddConcert")
	public String addConcertFrm(@ModelAttribute Concert con, Model model) {
		Concert result = conService.addConcert(con);
		
		if(result != null && con.getId() > 0) {
			model.addAttribute("message", "Concierto agregada correctamente");
			return "redirect:/MenuConciertos";
		}
		
		model.addAttribute("message", "Error al crear concierto");
		return "redirect:/MenuConciertos";
	}
	
	@PostMapping("/UpdateConcert")
	public String updateConcert(@ModelAttribute Concert con, Model model) {
		Concert conUpdated = conService.updateConcert(con);
		
		if(conUpdated != null && conUpdated.getId() > 0) {
			model.addAttribute("message", "Concierto actualizado correctamente");
			return "redirect:/MenuConciertos";
		}

		model.addAttribute("message", "Error al actualizar concierto");
		return "redirect:/MenuConciertos";
	}
}
