package es.ildedev.api_recetas.security;

import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

	public static String getUsernameAutenticado() {
		return SecurityContextHolder.getContext().getAuthentication().getName();
	}

}
