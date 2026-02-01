package com.ManagementWebApp.ManagementWebApp.Model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "Email")
public class Email implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEmail;

    @ManyToOne(optional = false)
    @MapsId("mittenteEmail")
    private Utente mittenteEmail;

    @ManyToOne(optional = false)
    @MapsId("destinatarioEmail")
    private Utente destinatarioEmail;    
    @Column(name = "Messaggio", nullable = false)
    private String messaggio;
    
    protected Email() {}
    
    public Email(Integer idEmail, Utente mittenteEmail, Utente destinatarioEmail, String messaggio) {
    	this.idEmail = idEmail;
    	this.mittenteEmail = mittenteEmail;
    	this.destinatarioEmail = destinatarioEmail;
    	this.messaggio = messaggio;
    }

	public String getMessaggio() {
		return messaggio;
	}

	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
	}

	@Override
	public String toString() {
		return "Email [idEmail=" + idEmail + ", mittenteEmail=" + mittenteEmail.getIdUtente() + ", destinatarioEmail=" + destinatarioEmail.getIdUtente() + ", messaggio=" + messaggio
				+ "]";
	}

	public Integer getIdEmail() {
		return idEmail;
	}

	public void setIdEmail(Integer idEmail) {
		this.idEmail = idEmail;
	}

	public Utente getMittenteEmail() {
		return mittenteEmail;
	}

	public void setMittenteEmail(Utente mittenteEmail) {
		this.mittenteEmail = mittenteEmail;
	}

	public Utente getDestinatarioEmail() {
		return destinatarioEmail;
	}

	public void setDestinatarioEmail(Utente destinatarioEmail) {
		this.destinatarioEmail = destinatarioEmail;
	}
    
}