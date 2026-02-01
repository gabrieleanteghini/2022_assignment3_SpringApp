package com.ManagementWebApp.ManagementWebApp.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ManagementWebApp.ManagementWebApp.Model.MembroTeam;

@Repository
public interface MembroTeamRepository extends CrudRepository<MembroTeam, Integer> {}