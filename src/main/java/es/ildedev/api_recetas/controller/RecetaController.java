package es.ildedev.api_recetas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import es.ildedev.api_recetas.dto.*;
import es.ildedev.api_recetas.service.RecetaService;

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
	public ResponseEntity<RecetaResponseDTO> crearReceta(@RequestBody RecetaRequestDTO request){
		RecetaResponseDTO response = recetaService.crearReceta(request);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<RecetaResponseDTO>> obtenerTodas(){
		return ResponseEntity.ok(recetaService.obtenerTodas());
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
}
