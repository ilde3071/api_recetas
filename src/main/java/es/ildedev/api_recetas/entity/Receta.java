package es.ildedev.api_recetas.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

/**
 * La entidad representa el modelo de dominio
 */
@Entity
@Table(name = "recetas")
public class Receta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 100)
	private String titulo;
	
	@Column(length = 1000)
	private String descripcion;
	
	@Column(nullable = false, length = 2000)
	private String ingredientes;
	
	@Column(nullable = false, length = 3000)
	private String pasos;
	
	@Column(nullable = false, name = "fecha_creacion")
	private LocalDateTime fechaCreacion;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "usuario_id", nullable = false)
	private Usuario usuario;

	// CONSTRUCTORS
	// ------------
	// Constructor vacío (OBLIGATORIO para JPA)
	protected Receta(){
		
	}
	
	public Receta(String titulo, String descripcion, String ingredientes, String pasos) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.ingredientes = ingredientes;
        this.pasos = pasos;
        this.fechaCreacion = LocalDateTime.now();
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

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setIngredientes(String ingredientes) {
		this.ingredientes = ingredientes;
	}

	public void setPasos(String pasos) {
		this.pasos = pasos;
	}

}
