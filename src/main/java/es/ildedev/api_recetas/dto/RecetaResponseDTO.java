package es.ildedev.api_recetas.dto;

import java.time.LocalDateTime;

/**
 * Controla lo que sale de la API sin exponer la entidad
 */
public class RecetaResponseDTO {

	private Long id;
	private String titulo;
	private String descripcion;
	private String ingredientes;
	private String pasos;
	private LocalDateTime fechaCreacion;
	
	// CONSTRUCTOR
	// -----------
	public RecetaResponseDTO(Long id, String titulo, String descripcion, String ingredientes, String pasos,
			LocalDateTime fechaCreacion) {
		this.id = id;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.ingredientes = ingredientes;
		this.pasos = pasos;
		this.fechaCreacion = fechaCreacion;
	}

	// GETTERS AND SETTERS
	// -------------------
	public Long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getIngredientes() {
		return ingredientes;
	}

	public String getPasos() {
		return pasos;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	
}
