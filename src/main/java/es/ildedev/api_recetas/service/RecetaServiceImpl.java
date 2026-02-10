package es.ildedev.api_recetas.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import es.ildedev.api_recetas.dto.*;
import es.ildedev.api_recetas.entity.Receta;
import es.ildedev.api_recetas.entity.Usuario;
import es.ildedev.api_recetas.exception.AccesoDenegadoException;
import es.ildedev.api_recetas.exception.RecursoNoEncontradoException;
import es.ildedev.api_recetas.repository.RecetaRepository;
import es.ildedev.api_recetas.repository.UsuarioRepository;
import es.ildedev.api_recetas.security.SecurityUtils;

/**
 * Decide qué se hace (Lógica de negocio). Orquesta repositorios y convierte
 * Entity en DTOs.
 */
@Service
public class RecetaServiceImpl implements RecetaService {
	
	private final RecetaRepository recetaRepository;
	private final UsuarioRepository usuarioRepository;
	
	// CONSTRUCTOR
	// -----------
	public RecetaServiceImpl(RecetaRepository recetaRepository, UsuarioRepository usuarioRepository) {
		this.recetaRepository = recetaRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	@PreAuthorize("hasRole('USER')")
	public RecetaResponseDTO crearReceta(RecetaRequestDTO dto) {
		String username = SecurityUtils.getUsernameAutenticado();
		
		Usuario usuario = usuarioRepository.findByUsername(username).orElseThrow(() -> new AccesoDenegadoException("Usuario no encontrado"));
		
		Receta receta = new Receta(dto.getTitulo(), dto.getDescripcion(), dto.getIngredientes(), dto.getPasos());
		
		receta.setUsuario(usuario);
		
		Receta guardada = recetaRepository.save(receta);
		
		return mapToResponseDTO(guardada);
	}

	@Override
	public Page<RecetaResponseDTO> obtenerTodas(Pageable pageable) {
		return recetaRepository.findAll(pageable).map(this::mapToResponseDTO);
	}

	@Override
	public RecetaResponseDTO obtnerPorId(Long id) {
		Receta receta = recetaRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Receta no encontrada"));
		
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
		Receta receta = recetaRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Receta no encontrada"));
		
		recetaRepository.delete(receta);
	}

	@Override
	public RecetaResponseDTO actualizarReceta(Long id, RecetaRequestDTO dto) {
		
		Receta receta = recetaRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Receta no encontrada"));
		
		String username = SecurityUtils.getUsernameAutenticado();
		
		boolean esAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROL_ADMIN"));
		
		if(!receta.getUsuario().getUsername().equals(username) && !esAdmin) {
			throw new AccesoDenegadoException("No puedes modificar esta receta");
		}
		
		receta.setTitulo(dto.getTitulo());
		receta.setDescripcion(dto.getDescripcion());
		receta.setIngredientes(dto.getIngredientes());
		receta.setPasos(dto.getPasos());
		
		Receta guardada = recetaRepository.save(receta);
		
		return mapToResponseDTO(guardada);
	}

}
