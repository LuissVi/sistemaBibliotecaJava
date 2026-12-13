package biblioteca.modelo;

import java.util.Objects;

import biblioteca.interfaz.Exportable;

public class Socio implements Exportable {
	private String numSocio;
	private String nombre;
	private String email;

	public Socio(String numSocio, String nombre, String email) {

		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacío");
		}
		
		if (email == null || email.length() < 3 || !email.contains("@")) {
			throw new IllegalArgumentException("Email no válido: " + email);
		}
		this.numSocio = numSocio;
		this.nombre = nombre;
		this.email = email;
	}

	// Getters y Setters
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNumSocio() {
		return numSocio;
	}

	public void setNumSocio(String numSocio) {
		this.numSocio = numSocio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Socio - " + numSocio + " - " + nombre + " - " + email;
	}

	// equals
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;

		Socio socio = (Socio) obj;
		return Objects.equals(numSocio, socio.numSocio);
	}

	// hashCode
	@Override
	public int hashCode() {
		return Objects.hash(numSocio);
	}

	// TOCSV
	@Override
	public String toCSV() {
		return numSocio + ";" + nombre + ";" + email;
	}
}
