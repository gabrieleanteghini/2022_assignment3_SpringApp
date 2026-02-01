package com.ManagementWebApp.ManagementWebApp;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ManagementWebApp.ManagementWebApp.Model.Progetto;
import com.ManagementWebApp.ManagementWebApp.Repository.ProgettoRepository;

@Component

public class ScheduledJobs {
	
	@Autowired
	ProgettoRepository progettoRepository;
	
	@Scheduled(cron = "0 0 0 * * ?")
	public void checkDataInizioProgetto() {
		List<Progetto> progettiNonPartiti = progettoRepository.findProgettoByStato(Stato.Non_Partito);
		for (int i = 0; i < progettiNonPartiti.size(); i++) {
			if (progettiNonPartiti.get(i).getDataInizio().isEqual(LocalDate.now())) {
				progettiNonPartiti.get(i).setStatoProgetto(Stato.Attivo);
				progettoRepository.save(progettiNonPartiti.get(i));
			}
		}
	}
}
