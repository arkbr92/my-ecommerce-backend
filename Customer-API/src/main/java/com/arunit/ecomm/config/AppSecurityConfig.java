package com.arunit.ecomm.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.arunit.ecomm.service.MyUserDetailService;


import lombok.SneakyThrows;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {
	
	
	
	@Autowired
	private MyUserDetailService userDetailsService;

	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService); // implements UserDetailsService
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

	@Bean
	@SneakyThrows
	public AuthenticationManager authManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
	
	
	
	
	
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration configuration = new CorsConfiguration();
	    
	    // 1. Allow your Angular application's URL
	    configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
	    
	    // 2. Allow standard HTTP methods
	    configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    
	    // 3. Allow all headers (Content-Type, Authorization, etc.)
	    configuration.setAllowedHeaders(Arrays.asList("*"));
	    
	    // 4. Allow credentials if you plan to use Cookies/Sessions later
	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", configuration);
	    return source;
	}
	
	
	
	
	
	
	
	
	
	@Bean
	@SneakyThrows
	public SecurityFilterChain securityConfig(HttpSecurity http) {
	    http
	        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
	        .csrf(csrf -> csrf.disable())
	        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	        .authorizeHttpRequests(req -> req
	            .requestMatchers("/login", "/register", "/reset", "/forgot-pwd/**").permitAll()
	            // Using wildcards to ensure the permitAll catches the requests
	            .requestMatchers("/categories/**").permitAll() 
	            .requestMatchers("/products/**").permitAll()
	            .requestMatchers("/product/**").permitAll()
	            .requestMatchers("/productsByName/**").permitAll()
	            .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()
	            .anyRequest().authenticated()
	        );

	    return http.build();
	}
	
		
}
