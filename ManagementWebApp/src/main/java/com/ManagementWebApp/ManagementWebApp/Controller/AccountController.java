package com.ManagementWebApp.ManagementWebApp.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Model.Utente;
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;

@Controller
@ControllerAdvice
public class AccountController {
	@Autowired
	UtenteRepository utenteRepository;
	
	@GetMapping("/Home/Account")
	public String getViewAccount(@RequestParam(required=false) Integer idUtente, Model model) {
		if(UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
			Optional<Utente> utente = utenteRepository.findById(idUtente);
			model.addAttribute("idUtente", idUtente);
			model.addAttribute("Nome", utente.get().getNome());
			model.addAttribute("Cognome", utente.get().getCognome());
			model.addAttribute("Email", utente.get().getEmail());
			model.addAttribute("isModificabile", false);
			return "Account";	
		}
		
		else {
			return "redirect:/";
		}
	}
	
	@GetMapping("/Home/Account/ModificaAccount")
	public String getViewAccountModifica(@RequestParam(required = false) Integer idUtente, Model model) {
		Optional<Utente> utente = utenteRepository.findById(idUtente);
		model.addAttribute("idUtente", idUtente);
		model.addAttribute("Nome", utente.get().getNome());
		model.addAttribute("Cognome", utente.get().getCognome());
		model.addAttribute("Email", utente.get().getEmail());
		model.addAttribute("isModificabile", true);
		return "Account";
	}
	
	@PostMapping("/Home/Account/ModificaAccount")
	public String saveModificaAccount(
			@RequestParam Integer idUtente, 
			@RequestParam String Nome, 
			@RequestParam String Cognome, 
			@RequestParam String Email, 
			@RequestParam String Password, 
			RedirectAttributes redirectAttributes) {
		
		Optional<Utente> utente = utenteRepository.findById(idUtente);
		if(Password != "") {
			BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
            String hashedPassword = bCryptPasswordEncoder.encode(Password);
            utenteRepository.updateUtenteConPassword(idUtente, Nome, Cognome, Email, hashedPassword);
		}
		else {
			utenteRepository.updateUtenteSenzaPassword(idUtente, Nome, Cognome, Email);
		}
		redirectAttributes.addAttribute("idUtente", idUtente);
		return "redirect:/Home/Account";
	}
}
