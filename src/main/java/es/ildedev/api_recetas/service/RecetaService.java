package es.ildedev.api_recetas.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import es.ildedev.api_recetas.dto.*;

/**
 * Interfaz para implementar el Service.
 */
public interface RecetaService {

	RecetaResponseDTO crearReceta(RecetaRequestDTO dto);
	
	Page<RecetaResponseDTO> obtenerTodas(Pageable pageable);
	
	RecetaResponseDTO obtnerPorId(Long id);
	
	void borrarReceta(Long id);
	
	RecetaResponseDTO actualizarReceta(Long id, RecetaRequestDTO dto);
}
