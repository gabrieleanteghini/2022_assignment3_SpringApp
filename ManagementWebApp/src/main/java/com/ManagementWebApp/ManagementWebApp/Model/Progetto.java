package com.ManagementWebApp.ManagementWebApp.Model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.format.annotation.DateTimeFormat;

import com.ManagementWebApp.ManagementWebApp.Stato;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
@Table(name = "Progetto")
public class Progetto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idProgetto;
	@Column(name = "NomeProgetto", nullable = false)
	private String nomeProgetto;
	@Column(name = "DescrizioneProgetto", nullable = false)
	private String descrizioneProgetto;
	@Column(name = "Costo", nullable = false)
	private float costo;
	@Column(name = "DataInizio", nullable = false)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataInizio;
	@Column(name = "DataFine", nullable = false)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataFine;
	@ManyToOne
	@JoinColumn(nullable = false)
	private ProjectManager projectManager;
	@Column(name = "CostoEffettivo", nullable = false)
	private float costoEffettivo = 0;
	@Column(name = "DataFineEffettiva", nullable = true)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataFineEffettiva;
	@Column(name = "StatoProgetto", nullable = false)
	private Stato statoProgetto = Stato.Non_Partito;
	@OneToMany(mappedBy = "progetto")
    private Set<MembroTeam_Progetto> membriTeam = new HashSet<MembroTeam_Progetto>();
	
	public Progetto() {
	}
	
	public Progetto(String nomeProgetto, String descrizioneProgetto, float costo, LocalDate dataInizio,
			LocalDate dataFine, ProjectManager projectManager) {
		this.nomeProgetto = nomeProgetto;
		this.descrizioneProgetto = descrizioneProgetto;
		this.costo = costo;
		this.dataInizio = dataInizio;
		this.dataFine = dataFine;
		this.projectManager = projectManager;
	}
	
	public Progetto(int idProgetto, String nomeProgetto, String descrizioneProgetto, float costo, LocalDate dataInizio,
			LocalDate dataFine, ProjectManager projectManager) {
		this.idProgetto = idProgetto;
		this.nomeProgetto = nomeProgetto;
		this.descrizioneProgetto = descrizioneProgetto;
		this.costo = costo;
		this.dataInizio = dataInizio;
		this.dataFine = dataFine;
		this.projectManager = projectManager;
	}
	
	public Progetto(int idProgetto, String nomeProgetto, String descrizioneProgetto, Stato statoProgetto, float costo, LocalDate dataInizio,
			LocalDate dataFine, ProjectManager projectManager) {
		this.idProgetto = idProgetto;
		this.nomeProgetto = nomeProgetto;
		this.descrizioneProgetto = descrizioneProgetto;
		this.statoProgetto = statoProgetto;
		this.costo = costo;
		this.dataInizio = dataInizio;
		this.dataFine = dataFine;
		this.projectManager = projectManager;
	}
	public int getIdProgetto() {
		return idProgetto;
	}
	public String getNomeProgetto() {
		return nomeProgetto;
	}

	public String getDescrizioneProgetto() {
		return descrizioneProgetto;
	}

	public float getCosto() {
		return costo;
	}

	public LocalDate getDataInizio() {
		return dataInizio;
	}

	public LocalDate getDataFine() {
		return dataFine;
	}

	public float getCostoEffettivo() {
		return costoEffettivo;
	}

	public LocalDate getDataFineEffettiva() {
		return dataFineEffettiva;
	}
	
	public Stato getStato() {
		return statoProgetto;
	}
	
	public Set<MembroTeam_Progetto> getMembriTeam() {
		return membriTeam;
	}

	public void setNomeProgetto(String nome) {
		this.nomeProgetto = nome;
	}

	public void setDescrizioneProgetto(String descrizione) {
		this.descrizioneProgetto = descrizione;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setMembriTeam(Set<MembroTeam_Progetto> membriTeam) {
		this.membriTeam = membriTeam;
	}
	public void setCostoEffettivo(float costoEffettivo) {
		this.costoEffettivo = costoEffettivo;
	}

	public void setDataFineEffettiva(LocalDate dataFineEffettiva) {
		this.dataFineEffettiva = dataFineEffettiva;
	}

	public void setStatoProgetto(Stato input) {
		statoProgetto = input;
	}
	
	public ProjectManager getProjectManager() {
		return projectManager;
	}
	
	public void setProjectManager(ProjectManager projectManager) {
		this.projectManager = projectManager;
	}

	@Override
	public String toString() {
		return "Progetto [idProgetto=" + idProgetto + ", NomeProgetto=" + nomeProgetto + ", DescrizioneProgetto="
				+ descrizioneProgetto + ", Costo=" + costo + ", DataInizio=" + dataInizio + ", DataFine=" + dataFine
				+ ", ProjectManager=" + projectManager + ", CostoEffettivo=" + costoEffettivo + ", DataFineEffettiva="
				+ dataFineEffettiva + ", StatoProgetto=" + statoProgetto + ", MembriTeam=" + membriTeam + "]";
	}
	
	
}