package config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import com.model.User;
import com.service.MyUserDetailsService;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	@Autowired
	private MyUserDetailsService myUserDetailsService;
	
	@Autowired
	private JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	
		return http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth->auth.requestMatchers("/","/index.html","/app.js","/styles.css","/favicon.ico","/user/**","/login/**").permitAll() // âœ… FIRST allow
	            .anyRequest().authenticated()  ) 
		.userDetailsService(myUserDetailsService)
		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
		.build();
		
		
//		 return http
//		            .csrf(csrf -> csrf.disable())   // disable csrf
//		            .authorizeHttpRequests(auth -> auth
//		                    .anyRequest().permitAll()   // allow all APIs
//		            )
//		            .build();   // ðŸ”¥ MUST ADD THIS
//		
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	   
		return new BCryptPasswordEncoder(12);
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
		
	}
	
	
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		
//		UserDetails user1 = User.withDefaultPasswordEncoder()
//				.username("patient")
//				.password("patient123")
//				.roles("PATIENT")
//				.build();
//		
//		UserDetails user2 = User.withDefaultPasswordEncoder()
//				.username("doctor")
//				.password("doctor123")
//				.roles("DOCTOR")
//				.build();
//		
//				
//		
//		
//		return new InMemoryUserDetailsManager(user1,user2);
//		
//		
//}
// 

}


