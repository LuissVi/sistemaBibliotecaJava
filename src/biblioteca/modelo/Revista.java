package biblioteca.modelo;

public class Revista extends Recurso {
	private int numero;
	private String mes;

	public Revista(String codigo, String titulo, int anio, boolean disponible, int numero, String mes) {
		super(codigo, Recurso.capitalizarPalabras(titulo), anio, disponible);
		this.numero = numero;
		this.mes = Recurso.capitalizarPalabras(mes);
	}

	public int getNumero() {
		return numero;
	}

	public String getMes() {
		return mes;
	}

	@Override
	public int diasPrestamo() {
		return 7;
	}

	@Override
	public String getTipo() {
		return "REVISTA";
	}

	@Override
	public String toCSV() {
		return getTipo() + ";" + getCodigo() + ";" + getTitulo() + ";" + getAnio() + ";" + isDisponible() + ";" + numero
				+ ";" + mes;
	}

	@Override
	public String toString() {
		return super.toString() + " | " + numero + " | " + mes;
	}

}
