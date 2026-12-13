package biblioteca.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import biblioteca.modelo.Libro;
import biblioteca.modelo.Pelicula;
import biblioteca.modelo.Prestamo;
import biblioteca.modelo.Recurso;
import biblioteca.modelo.Revista;
import biblioteca.modelo.Socio;

public class Persistencia {

	// metodo estatico que crea y muestra los recursos vencidos en un .txt
	public static void generarInformeVencidos(List<Prestamo> vencidos) throws IOException {

		String nombre = "informe_" + LocalDate.now() + ".txt"; // nombre del archivo txt

		try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombre))) {

			writer.write("INFORME DE PRÉSTAMOS VENCIDOS - " + LocalDate.now());
			writer.newLine();
			writer.write("========================================");
			writer.newLine();
			writer.newLine();

			if (vencidos.isEmpty()) {
				writer.write("No hay préstamos vencidos.");
				writer.newLine();
			} else {

				for (Prestamo p : vencidos) {
					String linea = "Socio: " + p.getSocio().getNumSocio() + " (" + p.getSocio().getNombre() + ")"
							+ " | Recurso: " + p.getRecurso().getCodigo() + " (" + p.getRecurso().getTitulo() + ")"
							+ " | Fecha prevista: " + p.getFechaPrevista() + " | Retraso: " + p.diasRetraso() + " días";
					writer.write(linea);
					writer.newLine();
				}
			}
		}

		System.out.println("Informe generado: " + nombre);
	}

	// metodo para guardar 'recursos'(el catálogo del gestor)

	public static void guardarRecursos(Map<String, Recurso> catalogo) throws IOException {

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("recursos.csv"))) {

			for (Recurso r : catalogo.values()) { // recorre el catlogo(valores)

				writer.write(r.toCSV()); // escribe cada valor encontrado
				writer.newLine();
			}
		}
	}

	// metodo guardar socios
	public static void guardarSocios(Map<String, Socio> socios) throws IOException {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("socios.csv"))) {
			for (Socio s : socios.values()) {
				writer.write(s.toCSV());
				writer.newLine();
			}
		}
	}

	// metodo cargar socios
	public static void cargarSocios(Map<String, Socio> socios) throws IOException {
		File fichero = new File("socios.csv");
		if (!fichero.exists())
			return;
		try (BufferedReader reader = new BufferedReader(new FileReader(fichero))) {
			String linea;
			while ((linea = reader.readLine()) != null) {
				if (linea.isBlank())
					continue;
				String[] partes = linea.split(";");
				try {
					Socio s = new Socio(partes[0], partes[1], partes[2]);
					socios.put(partes[0], s);
				} catch (IllegalArgumentException e) {
					System.out.println("Socio ignorado: "+linea+ " --> "+ e.getMessage());
				}
				
			}
		}
	}

	/*
	 * metodo cargar recursos: recibe un parametro map vacio o con datos y añade
	 * recursos del fichero
	 */
	public static void cargarRecursos(Map<String, Recurso> catalogo) throws IOException {
		File fichero = new File("recursos.csv");
		if (!fichero.exists())
			return; // no hay fichero, no se carga nada

		catalogo.clear(); // vacía el map antes de cargar, ahora remplaza con
							// lo del fichero y no mezcle con datos previos;
							// ahora cargar = sustituir por lo del fichero

		try (BufferedReader reader = new BufferedReader(new FileReader(fichero))) {
			String linea;
			while ((linea = reader.readLine()) != null) { // lee una línea del fichero y lo guardas en 'linea',
															// luego compara si es diferente de null

				if (linea.isBlank())
					continue; // si la linea es vacia o con espacios la ignora
				String[] partes = linea.split(";"); // dentro de la linea; corta cada que encuentra un ';'
													// lo guarda en un arreglo de texto 'partes'

				String tipo = partes[0];
				String codigo = partes[1];
				String titulo = partes[2];
				int anio = Integer.parseInt(partes[3]); // el año del recurso es de tipo entero
				boolean disponible = Boolean.parseBoolean(partes[4]); //

				Recurso r;
				switch (tipo) {
				case "LIBRO":
					r = new Libro(codigo, titulo, anio, disponible, partes[5], Integer.parseInt(partes[6]));
					break; // sale del switch
				case "REVISTA":
					r = new Revista(codigo, titulo, anio, disponible, Integer.parseInt(partes[5]), partes[6]);
					break;
				case "PELICULA":
					r = new Pelicula(codigo, titulo, anio, disponible, partes[5], Integer.parseInt(partes[6]));
					break;
				default:
					continue; // tipo desconocido, se ignora(salta a la siguiente linea)
				}
				catalogo.put(codigo, r);
			}
		}
	}

	// metodo guardar prestamos: si no existe lo crea, si existe lo reescribe
	public static void guardarPrestamos(List<Prestamo> prestamos) throws IOException {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("prestamos.csv"))) {
			for (Prestamo p : prestamos) {
				writer.write(p.toCSV());
				writer.newLine();
			}
		}
	}

	// cargar prestamo:recibe tres parametros
	
	public static void cargarPrestamos(List<Prestamo> prestamos, Map<String, Recurso> catalogo,
			Map<String, Socio> socios) throws IOException {
		
		File fichero = new File("prestamos.csv");
		if (!fichero.exists())
			return;
		prestamos.clear();
		
		try (BufferedReader reader = new BufferedReader(new FileReader(fichero))) {
			String linea;
			while ((linea = reader.readLine()) != null) {
				if (linea.isBlank())
					continue;
				
				String[] partes = linea.split(";");
				String numSocio = partes[0];
				String codRecurso = partes[1];
				LocalDate fechaPrestamo = LocalDate.parse(partes[2]);
				LocalDate fechaPrevista = LocalDate.parse(partes[3]);
				LocalDate fechaDevolucion = partes[4].equals("null") ? null : LocalDate.parse(partes[4]);

				Socio socio = socios.get(numSocio);
				Recurso recurso = catalogo.get(codRecurso);
				if (socio == null || recurso == null)
					continue; // datos inconsistentes

				Prestamo p = new Prestamo(recurso, socio, fechaPrestamo);
				if (fechaDevolucion != null) {
					p.devolver(fechaDevolucion); // cierra el préstamo y libera el recurso
				}
				prestamos.add(p);
			}
		}
	}
}
