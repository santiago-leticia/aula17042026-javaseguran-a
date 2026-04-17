package br.com.fiap.projeto_musica.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//vamos ver se ela tem acesso ao endPoint 
@Component
public class JWTAuthFilter extends OncePerRequestFilter {
	
	//precisa de um serviço para aplicar nesse sistema 
	
	@Autowired
	private JWTUtil jwtUtil;
	
	//deprendencia
	private UserDetailsService detailsService;
	//como esse token vai chegar na nossa aplicação
	//vai chegar pelo cabecario de alteração ou heaper - authorization e ele começa a palavra bearer token
	//começa com essa palavra bearer token, ele implotar desse Bearer

	//metedo de filtagem 
	//o que é protegido na super classe deve ser implemento la 
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		//como saber qual é aquela função para saber que é valido 
		String header = request.getHeader("Authorization");
		
		if(header != null && header.startsWith("Bearer ")) {
			//agora temos um token valido para como podemos extandir dess token que vem da request 
			//entao vamos estadir pela chave public para ver se ela é de chaver public
			String token = header.substring(7);
			//se é null, entao saber se aquele token é invalido e abrir um sensao autotenticada 
			String username = jwtUtil.extrarUsername(token);
			
			if(username != null && SecurityContextHolder.getContext().getAuthentication() ==null) {
				//Para autentica uma avalição entao o usuario para a gente é uma avaliação de user 
				
				//validar o token
				UserDetails usuario = detailsService.loadUserByUsername(username);
				//função, a gente saber que ele é valido e sim vai nessa parte vai ser alidado
				if (jwtUtil.validarToken(token)) {
					//se ele for valido vai gerar uma auteticação nesse ocnceito com base nesse usuario 
					var autenticacao = new UsernamePasswordAuthenticationToken(username, null, usuario.getAuthorities());
					//usuario ser vinculado naquela senssao aberta e o segundo parametro é sessao do usuario
					//terceiro parametro saos as pevisoes que ele tem 
					SecurityContextHolder.getContext().setAuthentication(autenticacao);
					//vamos aplicar o filtro que fizemos agora
				}
			}
		}
		
		//VAI APLICAR O filtro.
		filterChain.doFilter(request, response);
	}

	//toda request vai ser valida para ver se ela ta enviando um token valido 
	
	
}
