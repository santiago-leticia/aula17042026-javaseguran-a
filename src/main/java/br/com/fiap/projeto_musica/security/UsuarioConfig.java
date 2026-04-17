package br.com.fiap.projeto_musica.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UsuarioConfig {

	//como descrevendo um metodo para gerar uma encrenção
	@Bean
	public UserDetailsService usuario() throws Exception {
		//esse aqui é o bean
		//usuario hardcode
		UserDetailsService usuario = 
				new InMemoryUserDetailsManager(
						User.withUsername("user").password("{noop}fiap").roles("USER").build());
		return usuario;
		
	}
}
