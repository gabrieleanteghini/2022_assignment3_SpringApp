package com.ManagementWebApp.ManagementWebApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam_Progetto;
import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam_ProgettoPK;

import jakarta.transaction.Transactional;

@Repository
public interface MembroTeam_ProgettoRepository extends CrudRepository<MembroTeam_Progetto, MembroTeam_ProgettoPK> {
	@Query("SELECT new MembroTeam_Progetto(id, membroTeam, progetto, ruolo) from MembroTeam_Progetto mt_p WHERE mt_p.id.idUtente = :idMembroTeam")
	List<MembroTeam_Progetto> findMembroTeam_ProgettobyMembroTeam(@Param("idMembroTeam") int idMembroTeam);
	
	@Query("SELECT new MembroTeam_Progetto(id, membroTeam, progetto, ruolo) from MembroTeam_Progetto mt_p WHERE mt_p.progetto.nomeProgetto = :nomeProgetto AND mt_p.id.idUtente = :idMembroTeam")
	List<MembroTeam_Progetto> findMembroTeam_ProgettobyNomeProgettoAndMembroTeam(@Param("nomeProgetto") String nomeProgetto, @Param("idMembroTeam") int idMembroTeam);
	
	@Query("SELECT new MembroTeam_Progetto(id, membroTeam, progetto, ruolo) from MembroTeam_Progetto mt_p WHERE mt_p.progetto.nomeProgetto = :nomeProgetto")
	List<MembroTeam_Progetto> findMembroTeam_ProgettobyNomeProgetto(@Param("nomeProgetto") String nomeProgetto);
	@Transactional
	@Modifying
	@Query("DELETE FROM MembroTeam_Progetto mt_p WHERE mt_p.id.idProgetto = :idProgetto")
	void deleteMembroTeam_ProgettobyProgetto(@Param("idProgetto") int idProgetto);
}