package tn.essat.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.essat.model.Role;
import tn.essat.model.User;


	
@Repository
public interface IRole extends JpaRepository<Role,Integer>{}
