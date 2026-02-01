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
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;

@Controller
@ControllerAdvice
public class EmailController {

    @Autowired
    UtenteRepository utenteRepository;
    @Autowired
    EmailRepository emailRepository;

    @GetMapping("/Home/Email")
    public String getViewMessaggi(@RequestParam("idUtente") int idUtente, Model model) {
        if(!UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
			return "redirect:/";
		}
        List<Email> emails = emailRepository.findEmailByReceiver(idUtente);
        model.addAttribute("idUtente", idUtente);
        model.addAttribute("emails", emails);
        return "Email";
    }
}