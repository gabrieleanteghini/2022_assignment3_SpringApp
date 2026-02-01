package com.ManagementWebApp.ManagementWebApp.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ManagementWebApp.ManagementWebApp.Model.ProjectManager;

@Repository
public interface ProjectManagerRepository extends CrudRepository<ProjectManager, Integer> {}