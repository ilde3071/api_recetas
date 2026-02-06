package es.ildedev.api_recetas.service;

import es.ildedev.api_recetas.dto.LoginRequestDTO;
import es.ildedev.api_recetas.dto.RegisterRequestDTO;

/**
 * Interfaz para implementar el Service.
 */
public interface UsuarioService {

	void registrar(RegisterRequestDTO dto);
	
	String login(LoginRequestDTO dto);
}
