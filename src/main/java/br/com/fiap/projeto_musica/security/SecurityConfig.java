package br.com.fiap.projeto_musica.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

//vai inserir uma inpedencia 
@Configuration
public class SecurityConfig {
	//propriedade quais sao as filtrar e abrir uma auteticação 
	//qual sao as rotas precisa de auteticação e validar a um conceito para validar se o token é valido
	//Segurança de auteticação entao vamos criar um segurança 
	//vamos utilizar a nossa filtrada e extandir um username 
	
	//criar um atributo para authFilter
	@Autowired
	private JWTAuthFilter authFilter;
	
	//vai pegar informação do HTTPSecurity
	@Bean
	public SecurityFilterChain filtar(HttpSecurity request) throws Exception{
		return null;
		
	}

}
