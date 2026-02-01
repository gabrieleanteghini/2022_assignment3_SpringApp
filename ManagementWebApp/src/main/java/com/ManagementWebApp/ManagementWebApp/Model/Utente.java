package com.ManagementWebApp.ManagementWebApp.Model;

import java.io.File;
import java.nio.file.Files;
import java.sql.Blob;
import java.util.Base64;
import java.util.HashSet;
import java.util.Set;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.aspectj.lang.reflect.CatchClauseSignature;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.util.ResourceUtils;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;

//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Entity
@Table(name = "Utente")
@Inheritance(strategy = InheritanceType.JOINED)
public class Utente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idUtente;
	@Column(name = "Nome", nullable = false)
	private String nome;
	@Column(name = "Cognome", nullable = false)
	private String cognome;
	@Column(name = "Email", nullable = false, unique = true)
	private String email;
	@Column(name = "Password", nullable = false)
	private String password;
	
	@OneToMany(mappedBy = "mittenteEmail")
    private Set<Email> mittenteEmail = new HashSet<Email>();
	
	@OneToMany(mappedBy = "destinatarioEmail")
    private Set<Email> destinatarioEmail = new HashSet<Email>();
	
	protected Utente() {
	}

	public Utente(String nome, String cognome, String email, String password) {
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.password = password;
	}
	
	public Utente(int idUtente, String nome, String cognome, String email, String password) {
		this.idUtente = idUtente;
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.password = password;
	}
	
	@Override
	public String toString() {
		return "Utente [idUtente=" + idUtente + ", Nome=" + nome + ", Cognome=" + cognome + ", Email=" + email
				+ ", Password=" + password + ", mittenteEmail=" + mittenteEmail + ", destinatarioEmail=" + destinatarioEmail + "]";
	}

	public int getIdUtente() {
		return idUtente;
	}

	public String getNome() {
		return nome;
	}

	public String getCognome() {
		return cognome;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public Set<Email> getMittenteEmail() {
		return mittenteEmail;
	}

	public void setMittenteEmail(Set<Email> mittenteEmail) {
		this.mittenteEmail = mittenteEmail;
	}

	public Set<Email> getDestinatarioEmail() {
		return destinatarioEmail;
	}

	public void setDestinatarioEmail(Set<Email> destinatarioEmail) {
		this.destinatarioEmail = destinatarioEmail;
	}

}
