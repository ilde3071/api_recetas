package es.ildedev.api_recetas.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true, length = 50)
	private String username;
	
	@Column(nullable = false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Rol rol;
	
	@OneToMany(mappedBy = "usuario")
	private List<Receta> recetas = new ArrayList<>();
	
	// CONSTRUCTORS
	// ------------
	protected Usuario() {
		
	}

	public Usuario(String username, String password, Rol rol) {
		this.username = username;
		this.password = password;
		this.rol = rol;
	}

	// GETTERS AND SETTERS
	// -------------------
	public Long getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public Rol getRol() {
		return rol;
	}

	public List<Receta> getRecetas() {
		return recetas;
	}
	
}
