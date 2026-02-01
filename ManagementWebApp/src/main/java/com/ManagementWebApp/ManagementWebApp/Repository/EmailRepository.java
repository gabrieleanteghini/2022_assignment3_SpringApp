package com.ManagementWebApp.ManagementWebApp.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.ManagementWebApp.ManagementWebApp.Model.Email;

import jakarta.transaction.Transactional;

@Repository
public interface EmailRepository extends CrudRepository<Email, Integer> {
    @Modifying
    @Query(value = "insert into Email (Messaggio, destinatarioEmail_idUtente, mittenteEmail_idUtente) VALUES (:body,:receiver,:sender)", nativeQuery = true)

    @Transactional
    void saveNewMessage(@Param("sender") int sender,@Param("receiver") int receiver, @Param("body") String body);

    @Query(value = "SELECT * FROM Email WHERE destinatarioEmail_idUtente = :receiver",nativeQuery = true)
    List<Email> findEmailByReceiver(@Param("receiver") int receiver);

    @Query(value = "SELECT * FROM Email WHERE mittenteEmail_idUtente = :sender",nativeQuery = true)
    List<Email> findEmailBySender(@Param("sender") int sender);
}