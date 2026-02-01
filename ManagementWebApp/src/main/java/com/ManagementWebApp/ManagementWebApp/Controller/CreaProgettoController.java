package com.ManagementWebApp.ManagementWebApp.Controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ManagementWebApp.ManagementWebApp.Model.Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.ProjectManager;
import com.ManagementWebApp.ManagementWebApp.Repository.ProgettoRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.ProjectManagerRepository;

@Controller
@ControllerAdvice
public class CreaProgettoController {
	@Autowired
	ProjectManagerRepository projectManagerRepository;
	
	@Autowired
    ProgettoRepository progettoRepository;
	
	@GetMapping("/Home/Progetti/CreaProgetto")
    public String getViewCreaProgetto(@RequestParam int idUtente, Model model) {
    	model.addAttribute("idUtente", idUtente);
    	model.addAttribute("progetto", new Progetto());
    	
    	Iterable<ProjectManager> projectManagers = projectManagerRepository.findAll();
    	model.addAttribute("projectManagers", projectManagers);
    	return "CreaProgetto";
    }
    
    @PostMapping("/Home/Progetti/CreaProgetto")
    public String creaProgetto(
    		@RequestParam int idUtente, 
    		@RequestParam String nomeProgetto,
    		@RequestParam String descrizioneProgetto,
    		@RequestParam float costo,
    		@RequestParam LocalDate dataInizio,
    		@RequestParam LocalDate dataFine,
    		@RequestParam int idProjectManager,
    		RedirectAttributes redirectAttributes) {
    	
    	Optional<ProjectManager> projectManager = projectManagerRepository.findById(idProjectManager);
    	progettoRepository.save(new Progetto(nomeProgetto, descrizioneProgetto, costo, dataInizio, dataFine, projectManager.get()));
    	redirectAttributes.addAttribute("idUtente", idUtente);
    	return "redirect:/Home/Progetti";
    }
}
