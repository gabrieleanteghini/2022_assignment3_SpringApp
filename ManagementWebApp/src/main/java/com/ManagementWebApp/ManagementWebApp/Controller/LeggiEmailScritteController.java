package com.ManagementWebApp.ManagementWebApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Model.Email;
import com.ManagementWebApp.ManagementWebApp.Repository.EmailRepository;

@Controller
@ControllerAdvice
public class LeggiEmailScritteController {
	 @Autowired
	 EmailRepository emailRepository;
	 
	@GetMapping("/Home/Email/LeggiEmailScritte")
    public String getViewMessaggiInviati(@RequestParam("idUtente") int idUtente, Model model) {
        if(!UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
			return "redirect:/";
		}
        List<Email> emails = emailRepository.findEmailBySender(idUtente);
        model.addAttribute("idUtente", idUtente);
        model.addAttribute("emails", emails);
        return "LeggiEmailScritte";
    }
}
