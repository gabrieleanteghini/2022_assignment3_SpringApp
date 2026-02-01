package com.ManagementWebApp.ManagementWebApp.Model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "MembroTeam_Progetto")
public class MembroTeam_Progetto implements Serializable {

    @EmbeddedId
    private MembroTeam_ProgettoPK id;
    
    @ManyToOne
    @MapsId("idUtente")
    @JoinColumn(name = "idUtente")
    private MembroTeam membroTeam;
    
    @ManyToOne
    @MapsId("idProgetto")
    @JoinColumn(name = "idProgetto")
    private Progetto progetto;    
    
    @Column(name = "Ruolo", nullable = false)
    private String ruolo;
    
    protected MembroTeam_Progetto() {
	}

	public MembroTeam_Progetto(MembroTeam_ProgettoPK id, MembroTeam membroTeam, Progetto progetto, String ruolo) {
		this.id = id;
		this.membroTeam = membroTeam;
		this.progetto = progetto;
		this.ruolo = ruolo;
	}
	
	public String getRuolo() {
		return ruolo;
	}

	public void setRuolo(String ruolo) {
		this.ruolo = ruolo;
	}

	public Progetto getProgetto() {
		return progetto;
	}

	public MembroTeam getMembroTeam() {
		return membroTeam;
	}

	@Override
	public String toString() {
		return "MembroTeam_Progetto [id=" + id + ", membroTeam=" + membroTeam.getIdUtente() + ", progetto=" + progetto.getIdProgetto() + ", ruolo="
				+ ruolo + "]";
	}
    
}