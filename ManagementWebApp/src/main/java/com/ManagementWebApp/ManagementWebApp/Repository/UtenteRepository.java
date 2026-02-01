package com.ManagementWebApp.ManagementWebApp.Repository;


import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.ManagementWebApp.ManagementWebApp.Model.Utente;

import jakarta.transaction.Transactional;

@Repository
public interface UtenteRepository extends CrudRepository<Utente, Integer> {
	
	@Query("SELECT new com.ManagementWebApp.ManagementWebApp.Model.Utente(idUtente, nome, cognome, email, password) from Utente u WHERE u.email = :email")
	Utente findUserByEmail(@Param("email") String email);
	
	@Transactional
	@Modifying
	@Query("UPDATE Utente u SET u.nome = :Nome, u.cognome = :Cognome, u.email = :Email, u.password = :Password WHERE u.idUtente = :idUtente")
	void updateUtenteConPassword(@Param("idUtente") int idUtente, @Param("Nome") String Nome, @Param("Cognome") String Cognome, @Param("Email") String Email, @Param("Password") String Password);
	
	@Transactional
	@Modifying
	@Query("UPDATE Utente u SET u.nome = :Nome, u.cognome = :Cognome, u.email = :Email WHERE u.idUtente = :idUtente")
	void updateUtenteSenzaPassword(@Param("idUtente") int idUtente, @Param("Nome") String Nome, @Param("Cognome") String Cognome, @Param("Email") String Email);
}