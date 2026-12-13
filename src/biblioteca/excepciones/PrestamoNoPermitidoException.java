package biblioteca.excepciones;

public class PrestamoNoPermitidoException extends Exception {
	public PrestamoNoPermitidoException() {}
	public PrestamoNoPermitidoException(String msg) {
		super(msg);
	}
}
