package tn.essat.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import tn.essat.dao.IUser;
import tn.essat.model.User;

@Service
public class UserServiceImp implements UserService{//moi mm qui gere les users « Voilà comment je récupère un utilisateur dans MA base de données ».
	
	@Autowired
	IUser dao;


	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		User u=dao.findByUsername(username);
		if (u==null)
		{
			 throw new UsernameNotFoundException("user n est pas existant");
		}
		return u;
	}


	public User findByUsername(String username) {
		return dao.findByUsername(username);
	}

}
