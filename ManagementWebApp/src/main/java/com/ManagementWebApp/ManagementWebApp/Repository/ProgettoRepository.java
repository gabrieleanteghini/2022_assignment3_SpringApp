package com.ManagementWebApp.ManagementWebApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ManagementWebApp.ManagementWebApp.Stato;
import com.ManagementWebApp.ManagementWebApp.Model.Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.ProjectManager;

@Repository
public interface ProgettoRepository extends CrudRepository<Progetto, Integer> {
	@Query(value = "SELECT new Progetto(idProgetto, nomeProgetto, descrizioneProgetto, statoProgetto, costo, dataInizio, dataFine, projectManager) from Progetto p WHERE p.projectManager = :projectManager")
	List<Progetto> findProgettoByProjectManager(@Param("projectManager") ProjectManager projectManager);
	
	@Query(value = "SELECT * FROM Progetto p JOIN (SELECT u.idUtente FROM Utente u JOIN ProjectManager pm ON (u.idUtente = pm.idUtente) WHERE u.idUtente = :idUtente) upm ON (p.projectManager_idUtente = upm.idUtente)", nativeQuery = true)
	List<Progetto> findProgettoByIdProjectManager(@Param("idUtente") int idUtente);
	
	@Query(value = "SELECT * FROM Progetto p JOIN (SELECT mt_p.idProgetto AS IDPROGETTO FROM MembroTeam_Progetto mt_p JOIN (SELECT u.idUtente FROM Utente u JOIN MembroTeam mt ON (u.idUtente = mt.idUtente) WHERE u.idUtente = :idUtente)  umt ON (mt_p.idUtente = umt.idUtente)) umtmt_p ON (p.idProgetto = umtmt_p.idProgetto)", nativeQuery = true)
	List<Progetto> findProgettoByIdMembroTeam(@Param("idUtente") int idUtente);
	
	@Query(value = "SELECT * FROM Progetto p WHERE p.nomeProgetto = :nomeProgetto", nativeQuery = true)
	List<Progetto> findProgettoByNome(@Param("nomeProgetto") String nomeProgetto);
	
	@Query("SELECT new Progetto(idProgetto, nomeProgetto, descrizioneProgetto, statoProgetto, costo, dataInizio, dataFine, projectManager) from Progetto p WHERE p.statoProgetto = :statoProgetto")
	List<Progetto> findProgettoByStato(@Param("statoProgetto") Stato statoProgetto);
	
	@Query(value = "SELECT * FROM Progetto", nativeQuery = true)
	List<Progetto> findAllProgetti();
}