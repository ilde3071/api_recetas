package es.ildedev.api_recetas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.ildedev.api_recetas.entity.Receta;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

}
