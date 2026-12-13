package biblioteca.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import biblioteca.interfaz.Exportable;

public class Prestamo implements Exportable {
	private Recurso recurso;
	private Socio socio;
	private LocalDate fechaPrestamo;
	private LocalDate fechaPrevista;
	private LocalDate fechaDevolucion; // null mientras no se devuelva

	public Prestamo(Recurso recurso, Socio socio, LocalDate fechaPrestamo) {
		if (recurso == null || socio == null) {
		    throw new IllegalArgumentException("Recurso y socio no pueden ser null");
		}
		this.recurso = recurso;
		this.socio = socio;
		this.fechaPrestamo = fechaPrestamo;
		this.fechaPrevista = fechaPrestamo.plusDays(recurso.diasPrestamo());//.plusDays() suma los dias y ajusta el mes
		this.fechaDevolucion = null;
		this.recurso.setDisponible(false);//cambia el estad	o del recurso al ser prestado
	}

	// GETTERS Y SETTERS

	public Recurso getRecurso() {
		return recurso;
	}

	public Socio getSocio() {
		return socio;
	}

	public LocalDate getFechaPrestamo() {
		return fechaPrestamo;
	}

	public LocalDate getFechaPrevista() {
		return fechaPrevista;
	}

	public LocalDate getFechaDevolucion() {
		return fechaDevolucion;
	}

	@Override
	public String toCSV() {
		// TOD:implemetar siguiente paso
		return socio.getNumSocio() + ";" + recurso.getCodigo() + ";" + fechaPrestamo + ";" + fechaPrevista + ";"
				+ (fechaDevolucion == null ? "null" : fechaDevolucion);
	}

	@Override
	public String toString() {
		return "Préstamo: " + socio.getNumSocio() + " (" + socio.getNombre() + ")" + " → " + recurso.getCodigo() + " ("
				+ recurso.getTitulo() + ")" + " | " + fechaPrestamo + " → " + fechaPrevista + " | devuelto: "
				+ (fechaDevolucion == null ? "no" : fechaDevolucion);
	}

	// METODOS

	/*verifica si un recurso esta prestado(true) o no(false)*/
	public boolean estaActivo() {
		return fechaDevolucion == null;// true o false(disponible para prestamo)
	}

	/* verifica si el tiempo de prestamo está vencido(V - F) */
	public boolean estaVencido() {
		return estaActivo() && LocalDate.now().isAfter(fechaPrevista);// se lee: Está activo Y la fecha de hoy es
																		// posterior a la fecha prevista
	}

	// dias pasados desde el fin de dias de préstamo
	public int diasRetraso() {
		LocalDate referencia;
		if (fechaDevolucion != null) {
			referencia = fechaDevolucion;
		} else if (estaVencido()) {
			referencia = LocalDate.now();
		} else {
			return 0;
		}

		long dias = ChronoUnit.DAYS.between(fechaPrevista, referencia);
		return (int) Math.max(dias, 0);
	}

	// es el encargado de actualizar los datos(atributos) al ser llamado
	public void devolver(LocalDate fecha) {
		if (!estaActivo()) {
			throw new IllegalStateException("El préstamo ya fue devuelto");//si es false lanza excepcion si ya fue devuelto
		}
		this.fechaDevolucion = fecha;
		this.recurso.setDisponible(true);
	}

}
