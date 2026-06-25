package com.amz.amazon.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.amz.amazon.service.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	  private  JwtService jwtService;
		
		@Autowired
		private  CustomUserDetailsService userDetailsService;

		    public JwtAuthenticationFilter(JwtService jwtService,
		                                   CustomUserDetailsService userDetailsService) {
		        this.jwtService = jwtService;
		        this.userDetailsService = userDetailsService;
		    }

		    @Override
		    protected void doFilterInternal(HttpServletRequest request,
		                                    HttpServletResponse response,
		                                    FilterChain filterChain)
		            throws ServletException, IOException {
		    	
		    	System.out.println("URI = " + request.getRequestURI());

		        String authHeader = request.getHeader("Authorization");
		        System.out.println("HEADER = " + authHeader);


		       

		        if (authHeader != null && authHeader.startsWith("Bearer ")) {

		            String token = authHeader.substring(7);

		            if (jwtService.isTokenValid(token)) {
		            	
		            	System.out.println("TOKEN VALID");

		                String username = jwtService.extractUsername(token);
		                System.out.println("USERNAME = " + username);

		               
		                var userDetails = userDetailsService.loadUserByUsername(username);

		                var authToken = new UsernamePasswordAuthenticationToken(
		                        userDetails, null, userDetails.getAuthorities());

		                authToken.setDetails(
		                        new WebAuthenticationDetailsSource().buildDetails(request));

		                SecurityContextHolder.getContext().setAuthentication(authToken);
		            }
		        }

		        filterChain.doFilter(request, response);
		    }


}
