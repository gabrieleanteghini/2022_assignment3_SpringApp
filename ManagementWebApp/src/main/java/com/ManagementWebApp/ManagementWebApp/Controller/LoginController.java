package com.ManagementWebApp.ManagementWebApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Model.Utente;
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;


@Controller
@ControllerAdvice
public class LoginController {
	@Autowired
	UtenteRepository utenteRepository;
	
    @GetMapping("/")
    public String getViewLogin(@ModelAttribute("utenteNonEsiste") String utenteNonEsiste, Model model) {
    	model.addAttribute("utenteNonEsiste", utenteNonEsiste);
        return "Login";
    }
    
    @PostMapping("/")
    public String controlloEsistenzaUtente(@RequestParam String email, @RequestParam String password, RedirectAttributes redirectAttributes) {
        Utente utente = utenteRepository.findUserByEmail(email);
        if (utente == null) {
        	redirectAttributes.addAttribute("utenteNonEsiste", "ERRORE: l'utente inserito non esiste");
        	return "redirect:/";
        }
        else {
        	BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
            String hashedPassword = bCryptPasswordEncoder.encode(password);
            if(bCryptPasswordEncoder.matches(password, utente.getPassword())) {
            	redirectAttributes.addAttribute("idUtente", utente.getIdUtente());
            	UtentiAttivi.aggiungiUtenteAttivo(utente.getIdUtente());
                return "redirect:/Home";
            }        	
            else 
            	redirectAttributes.addAttribute("utenteNonEsiste", "ERRORE: l'utente inserito non esiste");
        		return "redirect:/";
        }        	 
    }
    
    @GetMapping("/Logout")
    public String getViewLogout(@RequestParam int idUtente) {
    	if(UtentiAttivi.getUtentiAttivi().contains(idUtente))
    		UtentiAttivi.getUtentiAttivi().remove(UtentiAttivi.getUtentiAttivi().indexOf(idUtente));
        return "redirect:/";
    }
}