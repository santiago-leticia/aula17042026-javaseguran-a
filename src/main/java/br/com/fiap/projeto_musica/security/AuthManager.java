package br.com.fiap.projeto_musica.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

@Configuration
public class AuthManager {

	//esse bean tem o tipo de retorno e vai insjetar isso
	//na classe principal para saber qual tem auticaticao e adicionar uma nova musica
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
		//pensar assim que tipo de tratamento que devemos fazer nele
		//quem chamar isso vai ter que tratar essa sessao
	}
	
	//criar uma nova classe de securityonfigu
}
