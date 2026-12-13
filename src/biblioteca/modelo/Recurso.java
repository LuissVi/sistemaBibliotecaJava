package biblioteca.modelo;

import java.util.Objects;

import biblioteca.interfaz.Exportable;

public abstract class Recurso implements Exportable {
	private String codigo;
	private String titulo;
	private int anio;
	/** true = se puede prestar; false = está prestado actualmente. */
	private boolean disponible;

	/**
	 * Constructor común. Lo llaman las subclases con super(...). Es protected
	 * porque Recurso es abstracta: solo lo usan sus hijas.
	 */
	protected Recurso(String codigo, String titulo, int anio, boolean disponible) {
		if (titulo == null || titulo.isBlank()) {
			throw new IllegalArgumentException("El título no puede estar vacío");
		}
		if (codigo == null || codigo.isBlank()) {
			throw new IllegalArgumentException("El código no puede estar vacío");
		}
		this.codigo = codigo;
		this.titulo = titulo;
		this.anio = anio;
		this.disponible = disponible;
	}

	// ----- Getters -----
	// las subclases no pueden acceder directamente a los atributos(son private)
	// asi que necesitan estos getters para construir su toCSV()
	// para los toString() lo hacen con 'super.'
	public String getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public int getAnio() {
		return anio;
	}

	public boolean isDisponible() {
		return disponible;
	}

	// ---- setters ------
	// No hay setCodigo(): el código es la clave del Map y no debe cambiar.
	// disponible SÍ cambia (al prestar/devolver), así que necesita setter.
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	// sobreescribir hashCode
	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	// sobrescribir equals()
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;

		Recurso recurso = (Recurso) obj;
		return codigo.equals(recurso.codigo);
	}

	// ---- Métodos abstractos: cada subclase los implementa ----
	/**
	 * Días que se puede tener prestado el recurso. Libro=21, Revista=7, Pelicula=3.
	 */
	public abstract int diasPrestamo();

	/**
	 * Identificador de tipo: "LIBRO", "REVISTA" o "PELICULA". Se usa en toString()
	 * y en toCSV().
	 */
	public abstract String getTipo();

	/**
	 * Línea CSV completa del recurso, separada por ';'. Formato:
	 * TIPO;CODIGO;TITULO;ANIO;DISPONIBLE;CAMPO_EXTRA_1;CAMPO_EXTRA_2 Ejemplo:
	 * LIBRO;L001;El Quijote;1605;true;Miguel de Cervantes;1056
	 *
	 * Se declara abstracto en Recurso porque las 2 últimas columnas dependen del
	 * tipo y Recurso no las conoce. Cada subclase lo implementa.
	 */
	@Override
	public abstract String toCSV();

	/**
	 * Representación legible para humanos (NO es el CSV). Formato: [TIPO] CODIGO -
	 * TITULO (ANIO) - disponible: true/false Las subclases lo amplían con
	 * super.toString() + sus campos propios.
	 */

	@Override
	public String toString() {
		return "[" + getTipo() + "] " + codigo + " - " + titulo + "(" + anio + ") - disponible: " + disponible;
	}
	// metodo que transforma en mayúscula la primera letra de un texto separado por espacios
	public static String capitalizarPalabras(String texto) {
		
        if (texto == null || texto.isEmpty()) return texto;
        
        String[] palabras = texto.split(" "); // array strina a partir de cada espacio
        
        StringBuilder sb = new StringBuilder(); // contenedor vacio(útil para las palabras corregidas)
        for (String p : palabras) {
            if (p.isEmpty()) continue;
            String palabra=Character.toUpperCase(p.charAt(0))+p.substring(1).toLowerCase(); // convierte el primer
            																				// caracter de 'p' a
            																				// mayúscula
            sb.append(palabra).append(" ");	//'palabra' se mete al contenedor con un espacio   			
              
        }
        return sb.toString().trim(); // devuelve la palabra formateada quitando el espacio sobrante con  'trim()'
    }
}


