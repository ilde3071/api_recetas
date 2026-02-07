package es.ildedev.api_recetas.service;

import java.util.List;
import es.ildedev.api_recetas.dto.*;

/**
 * Interfaz para implementar el Service.
 */
public interface RecetaService {

	RecetaResponseDTO crearReceta(RecetaRequestDTO dto);
	
	List<RecetaResponseDTO> obtenerTodas();
	
	RecetaResponseDTO obtnerPorId(Long id);
	
	void borrarReceta(Long id);
	
	RecetaResponseDTO actualizarReceta(Long id, RecetaRequestDTO dto);
}
