package com.ManagementWebApp.ManagementWebApp.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="DirectorOfProjectManagement")
public class DirectorOfProjectManagement extends Utente{

  protected DirectorOfProjectManagement() {}

  public DirectorOfProjectManagement(String nome, String cognome, String email, String password) {
    super(nome, cognome, email, password);
  }
  
  @Override
  public String toString() {
	  return "DirectorOfProjectManagement ["+ super.toString()  +"]";
  }

}