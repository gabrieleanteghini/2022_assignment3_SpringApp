package com.ManagementWebApp.ManagementWebApp.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "ProjectManager")
public class ProjectManager extends Utente {
	@Column(name = "ProgettiCompletatiRientratiNeiLimiti", nullable = false)
	private int progettiCompletatiConSuccesso = 0;
	
	@Column(name = "ProgettiCompletatiConEccesso", nullable = false)
	private int progettiCompletatiConEccesso = 0;
	
	protected ProjectManager() {
	}

	public ProjectManager(String nome, String cognome, String email, String password) {
		super(nome, cognome, email, password);
	}


	public int getProgettiCompletatiConSuccesso() {
		return progettiCompletatiConSuccesso;
	}

	public void setProgettiCompletatiConSuccesso(int progettiCompletatiConSuccesso) {
		this.progettiCompletatiConSuccesso = progettiCompletatiConSuccesso;
	}

	public int getProgettiCompletatiConEccesso() {
		return progettiCompletatiConEccesso;
	}

	public void setProgettiCompletatiConEccesso(int progettiCompletatiConEccesso) {
		this.progettiCompletatiConEccesso = progettiCompletatiConEccesso;
	}

	@Override
	public String toString() {
		return "ProjectManager [" + super.toString() + ", progettiCompletatiConSuccesso=" + progettiCompletatiConSuccesso
				+ ", progettiCompletatiConEccesso=" + progettiCompletatiConEccesso + "]";
	}

}
