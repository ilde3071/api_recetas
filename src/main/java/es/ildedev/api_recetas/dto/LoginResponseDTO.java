package es.ildedev.api_recetas.dto;

public class LoginResponseDTO {

	private String token;
	
	// CONSTRUCTOR
	// -----------
	public LoginResponseDTO(String token) {
		this.token = token;
	}
	
	// GETTER
	// ------
	public String getToken() {
		return token;
	}
}
