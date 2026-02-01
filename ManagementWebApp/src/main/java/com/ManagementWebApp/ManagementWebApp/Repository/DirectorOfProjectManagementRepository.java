package com.ManagementWebApp.ManagementWebApp.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ManagementWebApp.ManagementWebApp.Model.DirectorOfProjectManagement;

@Repository
public interface DirectorOfProjectManagementRepository extends CrudRepository<DirectorOfProjectManagement, Integer> {
	
}