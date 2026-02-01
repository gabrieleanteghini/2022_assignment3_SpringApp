package com.ManagementWebApp.ManagementWebApp.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ManagementWebApp.ManagementWebApp.Stato;
import com.ManagementWebApp.ManagementWebApp.UtentiAttivi;
import com.ManagementWebApp.ManagementWebApp.Model.DirectorOfProjectManagement;
import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam_Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.ProjectManager;
import com.ManagementWebApp.ManagementWebApp.Repository.DirectorOfProjectManagementRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.MembroTeamRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.MembroTeam_ProgettoRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.ProgettoRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.ProjectManagerRepository;

@Controller
@ControllerAdvice
public class ProgettiController {
	@Autowired
    ProgettoRepository progettoRepository;
	@Autowired
	ProjectManagerRepository projectManagerRepository;
	@Autowired 
	DirectorOfProjectManagementRepository directorOfProjectManagementRepository;
	@Autowired 
	MembroTeamRepository membroTeamRepository; 
	@Autowired
	MembroTeam_ProgettoRepository membroTeam_ProgettoRepository;
	
    @GetMapping("/Home/Progetti")
    public String getViewProgetti(@RequestParam int idUtente, Model model) {
    	if(UtentiAttivi.getUtentiAttivi().contains(idUtente)) {
    		List<Progetto> progetti = new ArrayList<Progetto>();
        	Optional<DirectorOfProjectManagement> directorOfProjectManagement = directorOfProjectManagementRepository.findById(idUtente);
        	Optional<ProjectManager> projectManager = projectManagerRepository.findById(idUtente);
        	
        	if(directorOfProjectManagement.isPresent()) {
        		progetti = progettoRepository.findAllProgetti();
                model.addAttribute("progetti", progetti);
                model.addAttribute("tipoUtente", "DirectorOfProjectManagement");
                model.addAttribute("projectManagers", projectManagerRepository.findAll());
        		model.addAttribute("membri", membroTeamRepository.findAll());
        	}
        	
        	else if(projectManager.isPresent()) {
        		progetti = progettoRepository.findProgettoByProjectManager(projectManagerRepository.findById(idUtente).get());
        		model.addAttribute("progetti", progetti);
                model.addAttribute("tipoUtente", "ProjectManager");
                model.addAttribute("membri", membroTeamRepository.findAll());
        	}
        	
        	else {
        		List<MembroTeam_Progetto> membro_team_progetti = membroTeam_ProgettoRepository.findMembroTeam_ProgettobyMembroTeam(idUtente);
        		for (int i = 0; i <= membro_team_progetti.size() -1; i++)
        		{
        			progetti.add((membro_team_progetti.get(i).getProgetto()));
        		}
        		model.addAttribute("progetti", progetti);         
                model.addAttribute("tipoUtente", "MembroTeam");
        	}
        	
        	
        	model.addAttribute("idUtente", idUtente);
            return "Progetti";
    	}
    	
    	else {
			return "redirect:/";
		}
    }
    
    @PostMapping("/Home/Progetti/EliminaProgetto")
    public String eliminaProgetto(
    		@RequestParam int idUtente,
    		@RequestParam int idProgetto,
    		RedirectAttributes redirectAttributes) {
    	
    	membroTeam_ProgettoRepository.deleteMembroTeam_ProgettobyProgetto(idProgetto);
    	progettoRepository.deleteById(idProgetto);
    	
    	redirectAttributes.addAttribute("idUtente", idUtente);
    	return "redirect:/Home/Progetti";
    }
    
    @PostMapping("/Home/Progetti/RicercaProgetti")
    public String ricercaProgetti(
    		@RequestParam int idUtente,
    		@RequestParam String NomeProgetto,
    		@RequestParam String StatoProgetto,
    		@RequestParam String tipoUtente,
    		@RequestParam(required = false) Integer projectManager_idUtente,
    		@RequestParam(required = false) Integer membroTeam_idUtente,
    		Model model) {
    	
    	List<Progetto> progettiTrovati = new ArrayList<Progetto>();
    	if(NomeProgetto != "") {
    			progettiTrovati = progettoRepository.findProgettoByNome(NomeProgetto);	
    	}
    	else if(StatoProgetto != "") {
    		progettiTrovati = progettoRepository.findProgettoByStato(Stato.valueOf(StatoProgetto));			
    	}
    	else if(projectManager_idUtente != null) {
    		progettiTrovati = progettoRepository.findProgettoByIdProjectManager(projectManager_idUtente);
    	}
    	else if(membroTeam_idUtente != null) {
    		progettiTrovati = progettoRepository.findProgettoByIdMembroTeam(membroTeam_idUtente);
    	}
    	model.addAttribute("idUtente", idUtente);
    	model.addAttribute("progetti", progettiTrovati);
        model.addAttribute("tipoUtente", "DirectorOfProjectManagement");
        model.addAttribute("projectManagers", projectManagerRepository.findAll());
		model.addAttribute("membri", membroTeamRepository.findAll());
    	return "Progetti";
    }
}