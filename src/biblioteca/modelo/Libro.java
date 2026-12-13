package biblioteca.modelo;

public class Libro extends Recurso {

	private String autor;
	private int numPaginas;

	public Libro(String codigo, String titulo, int anio, boolean disponible, String autor, int numPaginas) {
		super(codigo, Recurso.capitalizarPalabras(titulo), anio, disponible);
		
	    if (autor == null || autor.isBlank()) {
	        throw new IllegalArgumentException("El autor no puede estar vacío");
	    }
	    if (numPaginas <= 0) {
	        throw new IllegalArgumentException("El número de páginas debe ser positivo");
	    }
		
		this.autor = Recurso.capitalizarPalabras(autor);
		this.numPaginas = numPaginas;
	}

	public String getAutor() {
		return autor;
	}

	public int getNumPaginas() {
		return numPaginas;
	}

	@Override
	public String toCSV() {
		return getTipo() + ";" + getCodigo() + ";" + getTitulo() + ";" + getAnio() + ";" + isDisponible() + ";" + autor
				+ ";" + numPaginas;
	}

	@Override
	public int diasPrestamo() {
		return 21;
	}

	@Override
	public String getTipo() {
		return "LIBRO";
	}

	@Override
	public String toString() {
		return super.toString() + " | " + autor + " | " + numPaginas;
	}

}
