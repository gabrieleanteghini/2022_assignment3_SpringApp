package com.ManagementWebApp.ManagementWebApp.Model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class MembroTeam_ProgettoPK implements Serializable {
    private int idUtente;
    private int idProgetto;
    
    protected MembroTeam_ProgettoPK() {
    }
    
    public MembroTeam_ProgettoPK(int idUtente, int idProgetto) {
        this.idUtente = idUtente;
        this.idProgetto = idProgetto;
    }

	public int getIdUtente() {
		return idUtente;
	}

	public void setIdUtente(int idUtente) {
		this.idUtente = idUtente;
	}

	public int getIdProgetto() {
		return idProgetto;
	}

	public void setIdProgetto(int idProgetto) {
		this.idProgetto = idProgetto;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idProgetto, idUtente);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MembroTeam_ProgettoPK other = (MembroTeam_ProgettoPK) obj;
		return idProgetto == other.idProgetto && idUtente == other.idUtente;
	}
    
    
}