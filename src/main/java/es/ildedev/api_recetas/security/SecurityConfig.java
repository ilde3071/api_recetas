package es.ildedev.api_recetas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Modificación de la configuración de seguridad por defecto
 */
@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
        // No CSRF en APIs REST
        .csrf(csrf -> csrf.disable())

        // No sesiones (JWT en el futuro)
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )

        // No login por defecto
        .formLogin(form -> form.disable())
        .httpBasic(basic -> basic.disable())

        // Permitimos todo por ahora
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/auth/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
            .requestMatchers(HttpMethod.DELETE, "/recetas/**").hasRole("ADMIN")
            .anyRequest().authenticated()
        );

		return http.build();
	}
}
