package com.ManagementWebApp.ManagementWebApp.Model;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "MembroTeam")
public class MembroTeam extends Utente {
	
	@OneToMany(mappedBy = "membroTeam")
    private Set<MembroTeam_Progetto> progetti = new HashSet<MembroTeam_Progetto>();
	
	protected MembroTeam() {
	}

	public MembroTeam(String nome, String cognome, String email, String password) {
		super(nome, cognome, email, password);
	}

	@Override
	public String toString() {
		return "MembroTeam [ "+ super.toString() + ", Progetti=" + progetti + "]";
	}

	public Set<MembroTeam_Progetto> getProgetti() {
		return progetti;
	}

	public void setProgetti(Set<MembroTeam_Progetto> progetti) {
		this.progetti = progetti;
	}
}