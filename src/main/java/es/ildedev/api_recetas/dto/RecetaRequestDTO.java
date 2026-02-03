package es.ildedev.api_recetas.dto;

/**
 * Controla lo que entra en la API sin exponer la entidad
 */
public class RecetaRequestDTO {

	private String titulo;
	private String descripcion;
	private String ingredientes;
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
