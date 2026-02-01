package com.ManagementWebApp.ManagementWebApp.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Exception.UtenteNotFoundException;
import com.ManagementWebApp.ManagementWebApp.Model.Utente;
import com.ManagementWebApp.ManagementWebApp.Repository.EmailRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;

@Controller
@ControllerAdvice
public class ScriviEmailController {
	@Autowired
    UtenteRepository utenteRepository;
	@Autowired
	EmailRepository emailRepository;
	@GetMapping("/Home/Email/ScriviEmail")
    public String getScriviMail(@RequestParam(required=false) Integer idUtente, Model model) {
        if(!UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
			return "redirect:/";
		}
        model.addAttribute("idUtente", idUtente);
        return "ScriviEmail";
    }

    @PostMapping("/api/Messaggi/InviaEmail")
    public @ResponseBody String inviaMail(
        @RequestParam("sender") int idSender,
        @RequestParam("receiver") String mailReceiver,
        @RequestParam("mail_body") String body) 
    {
        Optional<Utente> sender = utenteRepository.findById(idSender);
        if(!sender.isPresent()) throw new UtenteNotFoundException("Mittente non presente");
        Utente receiver = utenteRepository.findUserByEmail(mailReceiver);
        if(receiver == null) throw new UtenteNotFoundException("Destinatario non presente");
        //Email email = new Email(1, sender.get(), receiver, body);
        emailRepository.saveNewMessage(idSender, receiver.getIdUtente(), body);
        return "Operazione Riuscita";
    }
}
