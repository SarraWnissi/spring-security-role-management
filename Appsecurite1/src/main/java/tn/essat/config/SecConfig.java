package tn.essat.config;



import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import tn.essat.service.UserService;



@Configuration // bech tabda loula texecuta
@EnableWebSecurity
public class SecConfig extends WebSecurityConfigurerAdapter{//contient 2 methodes et un bean
	
	@Autowired
	
	UserService service;
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {//permet de définir les authentifications à l’application web (les
		//utilisateurs et les rôles)
		PasswordEncoder crt = cryptage();
		auth.userDetailsService(service).passwordEncoder (crt);
		
	/*
	 // authentif dynamique
			auth.jdbcAuthentication().dataSource(data)
			.usersByUsernameQuery("select username as principal, password as credentials, active from user where username=?")

			.authoritiesByUsernameQuery("select username as principal, role as role from user_role where username=?")

			.passwordEncoder(crt)
			.rolePrefix("ROLE_");

			}
		
		
		
		*/}
		
	
@Override
protected void configure(HttpSecurity http) throws Exception {//gérer les autorisations d’accès à l’application web (selon les url et les rôles des utilisateurs
	http.formLogin();//// page de login par défaut générée par Spring
	http.authorizeRequests().antMatchers("/add", "/delete").hasRole("ADMIN");
	http.authorizeRequests().anyRequest().authenticated();//// tout le reste nécessite une connexion
	http.csrf().disable();// protection contre les attaques CSRF
	//Une attaque CSRF consiste à tromper un utilisateur authentifié (déjà connecté à un site web) 
	//pour qu’il exécute à son insu une action non désirée sur ce site.
}
	
	@Bean
	public PasswordEncoder cryptage() {//L’implémentation de PasswordEncoder utilise la fonctionde hachage fort BCrypt.
		return new BCryptPasswordEncoder();//Ce bean sera utiliser pour crypter le mot de passe.
	}
}
