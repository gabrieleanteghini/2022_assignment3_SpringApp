package com.ManagementWebApp.ManagementWebApp.Controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ManagementWebApp.ManagementWebApp.Stato;
import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam;
import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam_Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam_ProgettoPK;
import com.ManagementWebApp.ManagementWebApp.Model.Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.ProjectManager;
import com.ManagementWebApp.ManagementWebApp.Repository.DirectorOfProjectManagementRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.MembroTeamRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.MembroTeam_ProgettoRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.ProgettoRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.ProjectManagerRepository;
import com.ManagementWebApp.ManagementWebApp.Repository.UtenteRepository;

@Controller
@ControllerAdvice
public class DettaglioProgettoController {
	@Autowired
    ProgettoRepository progettoRepository;
    @Autowired
    MembroTeamRepository membroTeamRepository;
    @Autowired
    UtenteRepository utenteRepository;
    @Autowired
    MembroTeam_ProgettoRepository membroTeam_ProgettoRepository;
	@Autowired
    DirectorOfProjectManagementRepository directorOfProjectManagementRepository;
	@Autowired
    ProjectManagerRepository projectManagerRepository;
	
	@GetMapping("/Home/Progetti/DettaglioProgetto")
    public String getViewDettagliProgetto(@RequestParam int idUtente, @RequestParam int idProgetto, @RequestParam String tipoUtente, Model model, RedirectAttributes redirectAttributes){

        Optional<Progetto> progetto = progettoRepository.findById(idProgetto);
        model.addAttribute("progetto", progetto.get());
        
        Iterable<MembroTeam> membri = membroTeamRepository.findAll();
        model.addAttribute("listaMembri", membri);

        List<MembroTeam> membriProgetto = new ArrayList<>();
        membri.forEach((membro) -> {
            membro.getProgetti().forEach((prog) -> {
                if(prog.getProgetto().getIdProgetto() == idProgetto)
                {
                    Set<MembroTeam_Progetto> membroTeamProgetto 
                    = new HashSet<MembroTeam_Progetto>();
                    membroTeamProgetto.add(prog);
                    membro.setProgetti(membroTeamProgetto);
                    membriProgetto.add(membro);
                }
            }); 
        });
        model.addAttribute("idUtente", idUtente);
        model.addAttribute("membriProgetto", membriProgetto);
        model.addAttribute("tipoUtente", tipoUtente);
        return "DettaglioProgetto";
    }

    @PostMapping("/api/DettaglioProgetto/AggiungiMembro")
    public @ResponseBody String saveMembriTeamFromProgetto(
        @RequestParam(name = "idProgetto") int idProgetto,
        @RequestParam(name = "idUtente") int idUtente,
        @RequestParam(name = "ruolo") String ruolo)
    {
        Optional<MembroTeam> membro = membroTeamRepository.findById(idUtente);
        if(!membro.isPresent()) throw new RuntimeException("Operazione Fallita");
        Optional<Progetto> progetto = progettoRepository.findById(idProgetto);
        if(!progetto.isPresent()) throw new RuntimeException("Operazione Fallita");

        MembroTeam_ProgettoPK pk = new MembroTeam_ProgettoPK(idUtente, idProgetto);
        MembroTeam_Progetto membroTeam_Progetto = new MembroTeam_Progetto(pk, membro.get(), progetto.get(), ruolo);
        membroTeam_ProgettoRepository.save(membroTeam_Progetto);
        return "Operazione Riuscita";
    }

    @PostMapping("/api/DettaglioProgetto/RimuoviMembro")
    public @ResponseBody String deleteMembriTeamFromProgetto(
        @RequestParam(name = "idProgetto") int idProgetto,
        @RequestParam(name = "idUtente") int idUtente)
    {
        Optional<MembroTeam> membro = membroTeamRepository.findById(idUtente);
        if(!membro.isPresent()) throw new RuntimeException("Operazione Fallita");
        Optional<Progetto> progetto = progettoRepository.findById(idProgetto);
        if(!progetto.isPresent()) throw new RuntimeException("Operazione Fallita");

        MembroTeam_ProgettoPK pk = new MembroTeam_ProgettoPK(idUtente, idProgetto);
        membroTeam_ProgettoRepository.deleteById(pk);
        return "Operazione Riuscita";
    }

    @PostMapping("/api/DettaglioProgetto/Salva")
    public String salvaDettagliProgetto(
    	@RequestParam(required = false) int idUtente,
        @RequestParam(required = false) int idProgetto,
        @RequestParam String nomeProgetto,
        @RequestParam String descrizioneProgetto,
        @RequestParam float costo,
        @RequestParam(required = false) LocalDate dataInizio,
        @RequestParam(required = false) LocalDate dataFine,
        @RequestParam(required = false) String statoProgetto,
        @RequestParam float costoEffettivo,
        @RequestParam(required = false) ProjectManager projectManager,
        RedirectAttributes redirectAttributes
        ) {
        Optional<Progetto> queryResult = progettoRepository.findById(idProgetto);
        if(queryResult.isPresent()){
            Progetto progetto = queryResult.get();
            progetto.setNomeProgetto(nomeProgetto);
            progetto.setDescrizioneProgetto(descrizioneProgetto);
            progetto.setCosto(costo);
            progetto.setCostoEffettivo(costoEffettivo);
            //Se viene effettivamente modificato lo stato
            if(statoProgetto != "")
            {
            	progetto.setStatoProgetto(Stato.valueOf(statoProgetto));
            	//Se lo stato modificato corrisponde a 'Concluso'
            	if (Stato.valueOf(statoProgetto) == Stato.Concluso) {
            		ProjectManager pm = progetto.getProjectManager();
            		progetto.setDataFineEffettiva(LocalDate.now());
            		//Se il progetto ha superato i limiti temporali o di costo
            		if(progetto.getCostoEffettivo() > progetto.getCosto() || progetto.getDataFineEffettiva().isAfter(dataFine))
            			pm.setProgettiCompletatiConEccesso(pm.getProgettiCompletatiConEccesso() + 1);
            		else 
            			pm.setProgettiCompletatiConSuccesso(pm.getProgettiCompletatiConSuccesso() + 1);
					projectManagerRepository.save(pm);
            	}
            }
            	
            progettoRepository.save(progetto);       
        }
        redirectAttributes.addAttribute("idUtente", idUtente);
        return "redirect:/Home/Progetti";
    }
}
