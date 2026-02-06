package es.ildedev.api_recetas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import es.ildedev.api_recetas.dto.LoginRequestDTO;
import es.ildedev.api_recetas.dto.LoginResponseDTO;
import es.ildedev.api_recetas.dto.RegisterRequestDTO;
import es.ildedev.api_recetas.service.UsuarioService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final UsuarioService usuarioService;

	// CONSTRUCTOR
	// -----------
	public AuthController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<Void> register(@RequestBody RegisterRequestDTO request){
		usuarioService.registrar(request);
		
		return new ResponseEntity<>(HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
		String token = usuarioService.login(request);
		
		return ResponseEntity.ok(new LoginResponseDTO(token));
	}
}
