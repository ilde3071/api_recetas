package es.ildedev.api_recetas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.ildedev.api_recetas.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	Optional<Usuario> findByUsername(String username);
	
	boolean existsByUsername(String username);
}
