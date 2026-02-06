package es.ildedev.api_recetas.dto;

public class RegisterRequestDTO {

	private String username;
	private String password;
	
	// CONSTRUCTOR
	// -----------
	public RegisterRequestDTO() {
		
	}

	// GETTERS AND SETTERS
	// -------------------
	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}
	
}
