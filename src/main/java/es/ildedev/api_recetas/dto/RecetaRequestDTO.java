package es.ildedev.api_recetas.dto;

import jakarta.validation.constraints.*;

/**
 * Controla lo que entra en la API sin exponer la entidad
 */
public class RecetaRequestDTO {

	@NotBlank(message = "El título es obligatorio")
	@Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
	private String titulo;
	
	@Size(max = 1000, message = "La descripción no puede tener más de 1000 caracteres")
	private String descripcion;
	
	@NotBlank(message = "Los ingredientes son obligatorios")
	@Size(max = 2000)
	private String ingredientes;
	
	@NotBlank(message = "Los pasos son obligatorios")
	@Size(max = 3000)
	private String pasos;
	
	// CONSTRUCTOR
	// -----------
	public RecetaRequestDTO() {
	}
	
	// GETTERS AND SETTERS
	// -------------------
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getIngredientes() {
		return ingredientes;
	}

	public void setIngredientes(String ingredientes) {
		this.ingredientes = ingredientes;
	}

	public String getPasos() {
		return pasos;
	}

	public void setPasos(String pasos) {
		this.pasos = pasos;
	}
	
	
	
	
}
