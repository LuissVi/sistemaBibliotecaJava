package biblioteca.modelo;

public class Pelicula extends Recurso {
	private String director;
	private int duracion;

	public Pelicula(String codigo, String titulo, int anio, boolean disponible, String director, int duracion) {
		super(codigo, Recurso.capitalizarPalabras(titulo), anio, disponible);
		if(director.isBlank()) {
			throw new IllegalArgumentException("El campo no puede estar vacío");
		}
		this.director = Recurso.capitalizarPalabras(director);
		this.duracion = duracion;
	}

	public String getDirector() {
		return director;
	}

	public int getDuracion() {
		return duracion;
	}

	@Override
	public int diasPrestamo() {
		return 3;
	}

	@Override
	public String getTipo() {
		return "PELICULA";
	}

	@Override
	public String toCSV() {
		return getTipo() + ";" + getCodigo() + ";" + getTitulo() + ";" + getAnio() + ";" + isDisponible() + ";"
				+ director + ";" + duracion;
	}

	@Override
	public String toString() {
		return super.toString() + " | " + director + " | " + duracion;
	}

}
