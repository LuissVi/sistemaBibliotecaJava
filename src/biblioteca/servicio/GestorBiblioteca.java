package biblioteca.servicio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import biblioteca.excepciones.PrestamoNoPermitidoException;
import biblioteca.modelo.Libro;
import biblioteca.modelo.Pelicula;
import biblioteca.modelo.Prestamo;
import biblioteca.modelo.Recurso;
import biblioteca.modelo.Revista;
import biblioteca.modelo.Socio;

public class GestorBiblioteca {
	private Map<String, Recurso> catalogo; // clave = código
	private Map<String, Socio> socios; // clave = numSocio
	private List<Prestamo> prestamos; // sin clave

	public GestorBiblioteca() {
		this.catalogo = new HashMap<>();
		this.socios = new HashMap<>();
		this.prestamos = new ArrayList<>();
	}

	// getters de las colecciones (para que Persistencia y Main accedan)
	public Map<String, Recurso> getCatalogo() {
		return catalogo;
	}

	public Map<String, Socio> getSocios() {
		return socios;
	}

	public List<Prestamo> getPrestamos() {
		return prestamos;
	}

	// METODOS: ALTAS DE UN RECURSO

	// metodo posible errores no comprobadas(no deberia ocurrir)
	private void comprobarCodigoDuplicado(String codigo) {
		if (catalogo.containsKey(codigo)) {
			throw new IllegalStateException("El codigo ya existe: " + codigo);
		}
	}

	// metodo que da de alta un Libro
	public String altaLibro(String titulo, int anio, String autor, int numPaginas) {
		String codigo = generarCodigo("L");// generar el codigo
		comprobarCodigoDuplicado(codigo);// lanza excepcion si el codigo es repetido
		Libro libro = new Libro(codigo, titulo, anio, true, autor, numPaginas);// creamos el recurso con ese codigo
		catalogo.put(codigo, libro);// agrega al map
		return codigo;
	}

	// alta de una Revista
	public String altaRevista(String titulo, int anio, int numero, String mes) {
		String codigo = generarCodigo("R");// generar el codigo
		comprobarCodigoDuplicado(codigo);
		Revista revista = new Revista(codigo, titulo, anio, true, numero, mes);// creamos el recurso con ese
																				// codigo
		catalogo.put(codigo, revista);
		return codigo;
	}

	// alta de una pelicula

	public String altaPelicula(String titulo, int anio, String director, int duracion) {
		String codigo = generarCodigo("P");// generar el codigo
		comprobarCodigoDuplicado(codigo);
		Pelicula pelicula = new Pelicula(codigo, titulo, anio, true, director, duracion);// creamos el recurso con ese
																							// codigo
		catalogo.put(codigo, pelicula);
		return codigo;
	}

	// alta de socios

	public String altaSocio(String nombre, String email) {
		String codigo = generarNumSocio();
		
		if (socios.containsKey(codigo)) { // devuelve true si encuentra una clave identica
			throw new IllegalStateException("El codigo ya existe: " + codigo);
		}
		Socio socio = new Socio(codigo, nombre, email);
		socios.put(codigo, socio);
		return codigo;
	}

	// METODO BUSCAR POR TITULO
	public List<Recurso> buscarPorTitulo(String texto) {
		List<Recurso> resultado = new ArrayList<>();// lista almacena coincidencias
		String textoLower = texto.toLowerCase();// el argumento a minuscula
		for (Recurso r : catalogo.values()) {
			if (r.getTitulo().toLowerCase().contains(textoLower)) {// contains():busca coincidencia dels texto en el
																	// titulo
				resultado.add(r);
			}
		}
		return resultado;
	}

	// metodo listar, ordenado por titulos(copia los valores de map a una lista)
	public List<Recurso> listarCatalogo() {
		List<Recurso> lista = new ArrayList<>(catalogo.values());// solo valores del diccionario catalogo
		lista.sort(Comparator.comparing(Recurso::getTitulo, String.CASE_INSENSITIVE_ORDER));// Comparator.comparing():
																							// crea un comparador
																							// que compara pro un
																							// atributo
		return lista;
	}

	// metodo que muestra solo los prestamos activos(incluye vencidos no devueltos)
	public List<Prestamo> listarPrestamosActivos() {
		List<Prestamo> activos = new ArrayList<>();
		for (Prestamo p : prestamos) {
			if (p.estaActivo()) {
				activos.add(p);
			}
		}
		activos.sort(Comparator.comparing(Prestamo::getFechaPrevista));// ordena por defecto en forma descendente
		return activos;
	}

	// metodo que muestra los prestamos vencidos
	public List<Prestamo> listarPrestamosVencidos() {
		List<Prestamo> vencidos = new ArrayList<>(); // se crea una lista vacia
		for (Prestamo p : prestamos) { // recorre los prestamos
			if (p.estaVencido()) { // si hay vencidos
				vencidos.add(p); // lo incluye a la lista
			}
		}
		vencidos.sort(Comparator.comparing(Prestamo::getFechaPrevista)); // ordena
		return vencidos;
	}

	// metodo devolver un recurso(usamos un parametro: codigo del recurso a devolver)
	
	public Prestamo devolver(String codRecurso) throws PrestamoNoPermitidoException {
		
		Recurso recurso = catalogo.get(codRecurso); //verificamos si el recurso existe
		if (recurso == null) { // si recurso no existe lanza excepcion
			throw new PrestamoNoPermitidoException("No existe el recurso con código " + codRecurso);
		}

		Prestamo activo = null; 
		for (Prestamo p : prestamos) { // recorremos 'prestamo' guardando cada iteraccion en 'p'
			if (p.getRecurso().equals(recurso) && p.estaActivo()) { //comaparamos si ambos objetos son iguales;
																    // si es true
				activo = p; // p es un objeto
				break; //al encontrar la primera coincidencia se detiene
			}
		}
		
		if (activo == null) { // si por algun motivo es null lanza excepcion
			throw new PrestamoNoPermitidoException("No hay préstamo activo para el recurso " + codRecurso);
		}

		// Devolver: llamamos al metodo de Prestamo desde el objeto activo
		activo.devolver(LocalDate.now()); // el metodo devolver es void
		return activo; //retornamos el objeto
	}

	// metodo prestar: valida recurso y socio
	public Prestamo prestar(String codRecurso, String numSocio) throws PrestamoNoPermitidoException {

		Recurso recurso = catalogo.get(codRecurso);// extraemos el recurso desde el diccionario 'catalogo'

		// verificamos si existe
		if (recurso == null) {
			throw new PrestamoNoPermitidoException("No existe el recurso con código: " + codRecurso);
		}

		// verificamos socio
		Socio socio = socios.get(numSocio);
		if (socio == null) {
			throw new PrestamoNoPermitidoException("No existe el socio con número: " + numSocio);
		}

		// verificar si el recurso está o no disponible
		if (!recurso.isDisponible()) {
			throw new PrestamoNoPermitidoException("El recurso: " + codRecurso + " no está disponible");
		}

		// verificar prestamos activos del socio
		/*
		 * "Con stream() convertimos la lista de préstamos en un flujo para procesarla.
		 * Luego, filter recorre cada préstamo (cada p es de tipo Prestamo) y se queda
		 * solo con los que cumplen la condición: que su socio (p.getSocio()) sea igual
		 * al socio buscado (socio) y que el préstamo siga activo (p.estaActivo()).
		 * Finalmente, count() cuenta cuántos préstamos cumplen la condición."
		 */
		long activos = prestamos.stream().filter(p -> p.getSocio().equals(socio) && p.estaActivo()).count();
		if (activos >= 3) {
			throw new PrestamoNoPermitidoException("El socio " + numSocio + " ya tiene 3 préstamos activos");
		}

		// ver prestamos vencidos
		// anyMatch devuelve true si al menos un elemento cumple con la condicion
		// espesifica
		boolean tieneVencido = prestamos.stream().anyMatch(p -> p.getSocio().equals(socio) && p.estaVencido());
		if (tieneVencido) {
			throw new PrestamoNoPermitidoException("El socio " + numSocio + " tiene préstamos vencidos sin devolver");
		}

		Prestamo nuevoPrest = new Prestamo(recurso, socio, LocalDate.now());
		prestamos.add(nuevoPrest);
		return nuevoPrest;

	}

	/*
	 * metodo generador de codigos: antes de crear un recurso se crea el codigo
	 * recorriendo el map
	 */
	// codigo para recursos
	private String generarCodigo(String prefijo) {
		int max = 0;
		for (String cod : catalogo.keySet()) {// key.Set() busca las claves d el map
			if (cod.startsWith(prefijo)) {// verifica el prefijo
				int n = Integer.parseInt(cod.substring(1)); // devuelve desde la posicion 1 hasta el final(quita la
															// letra)
				if (n > max)
					max = n;
			}
		}
		return String.format("%s%03d", prefijo, max + 1);
	}

	// codigo para socios
	private String generarNumSocio() {
		int max = 0;
		for (String num : socios.keySet()) {
			int n = Integer.parseInt(num.substring(1));
			if (n > max)
				max = n;
		}
		return String.format("S%03d", max + 1);
	}
}
