package es.ildedev.api_recetas.exception;

public class RecursoYaExisteException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public RecursoYaExisteException(String mensaje) {
		super(mensaje);
	}
}
