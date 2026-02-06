package es.ildedev.api_recetas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import es.ildedev.api_recetas.dto.*;
import es.ildedev.api_recetas.entity.Receta;
import es.ildedev.api_recetas.repository.RecetaRepository;

/**
 * Decide qué se hace (Lógica de negocio). Orquesta repositorios y convierte
 * Entity en DTOs.
 */
@Service
public class RecetaServiceImpl implements RecetaService {
	
	private final RecetaRepository recetaRepository;
	
	// CONSTRUCTOR
	// -----------
	public RecetaServiceImpl(RecetaRepository recetaRepository) {
		this.recetaRepository = recetaRepository;
	}

	@Override
	@PreAuthorize("hasRole('USER')")
	public RecetaResponseDTO crearReceta(RecetaRequestDTO dto) {
		Receta receta = new Receta(dto.getTitulo(), dto.getDescripcion(), dto.getIngredientes(), dto.getPasos());
		
		Receta guardada = recetaRepository.save(receta);
		
		return mapToResponseDTO(guardada);
	}

	@Override
	public List<RecetaResponseDTO> obtenerTodas() {
		return recetaRepository.findAll().stream().map(this::mapToResponseDTO).collect(Collectors.toList());
	}

	@Override
	public RecetaResponseDTO obtnerPorId(Long id) {
		Receta receta = recetaRepository.findById(id).orElseThrow(() -> new RuntimeException("Receta no encontrada"));
		
		return mapToResponseDTO(receta);
	}
	
	/**
	 * Método privado de mapeo
	 */
	private RecetaResponseDTO mapToResponseDTO(Receta r) {
		return new RecetaResponseDTO(r.getId(), r.getTitulo(), r.getDescripcion(), r.getIngredientes(), r.getPasos(), r.getFechaCreacion());
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public void borrarReceta(Long id) {
		Receta receta = recetaRepository.findById(id).orElseThrow(() -> new RuntimeException("Receta no encontrada"));
		
		recetaRepository.delete(receta);
	}

}
