package es.ildedev.api_recetas.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.ildedev.api_recetas.dto.LoginRequestDTO;
import es.ildedev.api_recetas.dto.RegisterRequestDTO;
import es.ildedev.api_recetas.entity.Rol;
import es.ildedev.api_recetas.entity.Usuario;
import es.ildedev.api_recetas.exception.AccesoDenegadoException;
import es.ildedev.api_recetas.exception.RecursoYaExisteException;
import es.ildedev.api_recetas.repository.UsuarioRepository;
import es.ildedev.api_recetas.security.JwtUtil;

/**
 * Decide qué se hace (Lógica de negocio). Orquesta repositorios y convierte
 * Entity en DTOs.
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;

	// CONSTRUCTOR
	// -----------
	public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.usuarioRepository = usuarioRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}

	@Override
	public void registrar(RegisterRequestDTO dto) {

		if (usuarioRepository.existsByUsername(dto.getUsername())) {
			throw new RecursoYaExisteException("El usuario ya existe");
		}

		String passwordEncriptada = passwordEncoder.encode(dto.getPassword());

		Usuario usuario = new Usuario(dto.getUsername(), passwordEncriptada, Rol.USER);

		usuarioRepository.save(usuario);
	}

	@Override
	public String login(LoginRequestDTO dto) {

		Usuario usuario = usuarioRepository.findByUsername(dto.getUsername())
				.orElseThrow(() -> new AccesoDenegadoException("Credenciales inválidas"));

		if(!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
			throw new AccesoDenegadoException("Credenciales inválidas");
		}
		
		return jwtUtil.generarToken(usuario.getUsername());
	}

}
