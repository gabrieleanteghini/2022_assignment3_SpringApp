package com.ManagementWebApp.ManagementWebApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;


@Controller
@ControllerAdvice
public class HomeController {
	@Autowired
	UtenteRepository utenteRepository;
	
	@GetMapping("/Home")
	public String getViewHome(@RequestParam(required=false) Integer idUtente, Model model) {
		if(!UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
			return "redirect:/";
		}
		else 
			model.addAttribute("idUtente", idUtente);
			return "Home";
	}
}