package biblioteca.app;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import biblioteca.excepciones.PrestamoNoPermitidoException;
import biblioteca.modelo.Prestamo;
import biblioteca.modelo.Recurso;
import biblioteca.persistencia.Persistencia;
import biblioteca.servicio.GestorBiblioteca;

public class Main {

	private static GestorBiblioteca gestor = new GestorBiblioteca(); // se crea el gestor único para toda la clase
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Bienvenido a la biblioteca");
		cargarDatos();
		int opcion;
		do {
			mostrarMenu();
			opcion = leerOpcion(); // si es 9 detiene el flujo

			procesarOpcion(opcion); // ejecuta la opcion de acuerdo al argumento pasado

		} while (opcion != 9);
		guardarDatos();
		scanner.close();
		System.out.println("¡Hasta luego!");
	}

	// metodo que muestra el menu de opciones
	private static void mostrarMenu() {
		System.out.println("\n===== BIBLIOTECA =====");
		System.out.println("1. Dar de alta un recurso");
		System.out.println("2. Listar catálogo");
		System.out.println("3. Buscar por título");
		System.out.println("4. Dar de alta un socio");
		System.out.println("5. Prestar");
		System.out.println("6. Devolver");
		System.out.println("7. Listar préstamos activos");
		System.out.println("8. Generar informe");
		System.out.println("9. Salir - Guardar");
	}

	// metodo que carga los datos desde los ficheros
	private static void cargarDatos() {
		try {
			Persistencia.cargarRecursos(gestor.getCatalogo());
			Persistencia.cargarSocios(gestor.getSocios());
			Persistencia.cargarPrestamos(gestor.getPrestamos(), gestor.getCatalogo(), gestor.getSocios());
			System.out.println("Datos cargados: " + gestor.getCatalogo().size() + " recursos, "
					+ gestor.getSocios().size() + " socios, " + gestor.getPrestamos().size() + " préstamos.");
		} catch (IOException e) {
			System.out.println("Error al cargar: " + e.getMessage());
			System.out.println("Se empieza con colecciones vacías.");
		}
	}

	// metodo qu guarda datos
	private static void guardarDatos() {
		try {
			Persistencia.guardarRecursos(gestor.getCatalogo());
			Persistencia.guardarSocios(gestor.getSocios());
			Persistencia.guardarPrestamos(gestor.getPrestamos());
			System.out.println("Datos guardados.");
		} catch (IOException e) {
			System.out.println("Error al guardar: " + e.getMessage());
		}
	}

	// metodo que muestra un mensaje y permite escribir y leer ese texto
	private static String leerTexto(String mensaje) {
		while (true) {

			System.out.print(mensaje);
			String texto = scanner.nextLine().trim();

			if (!texto.isEmpty()) {
				return texto;
			}
			System.out.println("El campo no puede ser vacío.");
		}

	}

	/*
	 * metodo que muestra un mensaje pasado como argumento como indicador al usuario
	 * a su vez permite leer el dato ingresado por el usuario
	 */
	private static int leerEntero(String mensaje) {

		while (true) { // recurso infinito; se detiene con un dato válido
			try {
				System.out.print(mensaje); // sin 'ln' permite escribir sin salto de linea

				return Integer.parseInt(scanner.nextLine().trim()); // permite escribir al
																	// usuario y convierte el dato a entero;
																	// si es válido sale del while
			} catch (NumberFormatException e) {
				if (mensaje.equals("Opción: ")) { // comparación exacta
					System.out.println("Por favor, introduce un valor numérico(ver opciones)"); // excepcion si se
																								// ingresa // por ejem
																								// 'abc'
				} else {
					System.out.println("Por favor, introduce un valor numérico");

				}

			}

		}
	}

	// Opcion1: metodo para crear un recurso
	private static void altaRecurso() {

		System.out.println("\n--- ALTA DE RECURSO ---");
		System.out.println("Tipo: 1=Libro, 2=Revista, 3=Película");

		int tipo;

		while (true) {
			tipo = leerEntero("Tipo: "); // retorna un dato int
			if (tipo >= 1 && tipo <= 3) {
				break;
			}
			System.out.println("Tipo no válido(valores:(1)(2)(3))");
			System.out.println("Presiona Enter para continuar...");
			scanner.nextLine();
		}

		String titulo = leerTexto("Título: "); // muestra al usuario el String titulo como mensaje
		int anio = leerEntero("Año: ");

		try {
			String codigo;
			switch (tipo) {
			case 1:
				String autor = leerTexto("Autor: ");
				int paginas = leerEntero("Páginas: ");
				codigo = gestor.altaLibro(titulo, anio, autor, paginas);
				break;
			case 2:
				int numero = leerEntero("Número: ");
				String mes = leerTexto("Mes: ");
				codigo = gestor.altaRevista(titulo, anio, numero, mes);
				break;
			case 3:
				String director = leerTexto("Director: ");
				int duracion = leerEntero("Duración (min): ");
				codigo = gestor.altaPelicula(titulo, anio, director, duracion);
				break;
			default:
				return;
			}
			System.out.println("Recurso añadido con código: " + codigo);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		System.out.println("Presiona Enter para continuar...");
		scanner.nextLine();
	}

	private static int leerOpcion() {
		while (true) {

			int opcion = leerEntero("Opción: "); // texto que pide la opcion
			if (opcion >= 1 && opcion <= 9) {
				return opcion; // devuelve el dato int ingresado
			}
			System.out.println("Opción no válida. Debe ser entre 1 y 9.");// salta si no es int
		}
	}

	// opcion 2: método listar catálogo: muestra los recursos por titulo
	private static void listarCatalogo() {

		System.out.println("\n--- CATÁLOGO ORDENADO POR TÍTULO ---");
		List<Recurso> lista = gestor.listarCatalogo();

		if (lista.isEmpty()) {
			System.out.println("El catálogo está vacío");
		} else {
			for (Recurso r : lista) {
				System.out.println("• " + r);
			}
			System.out.println("Total: " + lista.size() + " Recursos");
		}
		System.out.println("Presiona Enter para continuar");
		scanner.nextLine();

	}

	// opcion3: buscar por título
	private static void buscarPorTitulo() {
		System.out.println("\n--- BUSCAR POR TÍTULO");
		String texto = leerTexto("Texto a buscar: "); // guarda el texto escrito

		List<Recurso> encontrados = gestor.buscarPorTitulo(texto);

		if (texto.isEmpty()) {
			System.out.println("El catálogo está vacío");
		} else {
			for (Recurso r : encontrados) {
				System.out.println("• " + r);
			}
			System.out.println("Total: " + encontrados.size() + " Recursos");
		}
		System.out.println("Presiona Enter para continuar");
		scanner.nextLine();
	}

	// opción 4: alta de socio: crear socio
	private static void altaSocio() {
		System.out.println("\n--- ALTA DE SOCIO ---");
		String nombre = leerTexto("Nombre: ");

		while (true) {
			String email = leerTexto("Email: ");
			try {
				String numSocio = gestor.altaSocio(nombre, email);
				System.out.println("Socio añadido con número: " + numSocio);
				break;

			} catch (IllegalArgumentException e) {
				System.out.println("Error: " + e.getMessage());
			}

		}
		System.out.println("Presione Enter para continuar");
		scanner.nextLine();
	}

// opcion 5: metodo prestar
	private static void prestar() {
		System.out.println("\n--- PRESTAR RECURSO");
//		System.out.println("--- Necesita código de recurso y número de socio");

		// se necesita
		String codRecurso = leerTexto("Código del recurso: ");
		String numSocio = leerTexto("número de socio: ");

		try {
			Prestamo p = gestor.prestar(codRecurso, numSocio);
			System.out.println("Presto realizado:");
			System.out.println(p);
			System.out.println("Fecha prevista de devolución: " + p.getFechaPrevista());
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("Error: " + e.getMessage());
		}

		System.out.println("Presiona Enter para continuar...");
		scanner.nextLine();
	}

	// opcion 6: devolver recurso
	private static void devolver() {
		System.out.println("\n--- DEVOLVER RECURSO ---");

		String codRecurso = leerTexto("Código del recurso: ");
		try {
			Prestamo p = gestor.devolver(codRecurso);
			System.out.println("Recurso devuelto:");
			System.out.println(p);

			long retraso = p.diasRetraso();
			if (retraso > 0) {
				System.out.println("Devuelto con retraso de " + retraso + " días.");
			} else {
				System.out.println("Devuelto a tiempo.");
			}
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("No se pudo devolver: " + e.getMessage());
		}
		System.out.println("Presiona Enter para continuar...");
		scanner.nextLine();
	}

	private static void listarPrestamosActivos() {
		System.out.println("PRÉSTAMOS ACTIVOS");

		List<Prestamo> activos = gestor.listarPrestamosActivos();

		if (activos.isEmpty()) {
			System.out.println("No hay préstamos activos.");
		} else {
			for (Prestamo p : activos) {
				String marca = p.estaVencido() ? " - VENCIDO" : "";
				System.out.println("• " + p + marca);
			}
			System.out.println(" Total: " + activos.size() + " préstamo(s) activo(s)");
		}

		System.out.println(" Presiona Enter para continuar...");
		scanner.nextLine();
	}

	// opcion8: generar informe
	private static void generarInforme() {
		System.out.println("\n--- GENERAR INFORME ---");
			try {
				Persistencia.generarInformeVencidos(gestor.listarPrestamosVencidos());
				System.out.println("Informe generado correctamente");
			} catch (IOException e) {
				System.out.println("Error al generar informe: "+e.getMessage());
			}
			System.out.println("Presina Enter para continuar...");
			scanner.nextLine();
	}

	// metodo que llama al metodo correpondiente
	private static void procesarOpcion(int opcion) {
		switch (opcion) {
		case 1:
			altaRecurso();
			break;
		case 2:
			listarCatalogo();
			break;
		case 3:
			buscarPorTitulo();
			break;
		case 4:
			altaSocio();
			break;
		case 5:
			prestar();
			break;
		case 6:
			devolver();
			break;
		case 7:
			listarPrestamosActivos();
			break;
		case 8:
			generarInforme();
			break;
		case 9:
			break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + opcion);
		}

	}

}
