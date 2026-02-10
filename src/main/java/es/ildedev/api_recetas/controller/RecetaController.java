package es.ildedev.api_recetas.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import es.ildedev.api_recetas.dto.*;
import es.ildedev.api_recetas.service.RecetaService;
import jakarta.validation.Valid;

/**
 * Recibe HTTP -> Llama al Service -> Devuelve respuesta
 */
@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

	private final RecetaService recetaService;

	// CONSTRUCTOR
	// -----------
	public RecetaController(RecetaService recetaService) {
		this.recetaService = recetaService;
	}
	
	@PostMapping
	public ResponseEntity<RecetaResponseDTO> crearReceta(@Valid @RequestBody RecetaRequestDTO request){
		RecetaResponseDTO response = recetaService.crearReceta(request);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<Page<RecetaResponseDTO>> obtenerTodas(@PageableDefault(size = 10, sort = "nombre") Pageable pageable){
		return ResponseEntity.ok(recetaService.obtenerTodas(pageable));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RecetaResponseDTO> obtenerPorId(@PathVariable Long id){
		return ResponseEntity.ok(recetaService.obtnerPorId(id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarReceta(@PathVariable Long id){
		recetaService.borrarReceta(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<RecetaResponseDTO> actualizarReceta(@PathVariable Long id, @Valid @RequestBody RecetaRequestDTO dto) {
		return ResponseEntity.ok(recetaService.actualizarReceta(id, dto));
	}
}
