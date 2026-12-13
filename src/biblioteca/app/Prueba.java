package biblioteca.app;

import java.io.IOException;
import java.time.LocalDate;

import biblioteca.excepciones.PrestamoNoPermitidoException;
import biblioteca.modelo.Libro;
import biblioteca.modelo.Pelicula;
import biblioteca.modelo.Prestamo;
import biblioteca.modelo.Recurso;
import biblioteca.modelo.Revista;
import biblioteca.modelo.Socio;
import biblioteca.persistencia.Persistencia;
import biblioteca.servicio.GestorBiblioteca;

public class Prueba {
	public static void main(String[] args) {
		Recurso a = new Libro("L001", "Trilce", 1900, true, "Cesar Vallejo", 457);// creado desde la clase padre
		Libro b = new Libro("L001", "Otro título", 2000, false, "Otro autor", 100);
		Libro c = new Libro("L999", "Trilce", 1900, true, "Cesar Vallejo", 457);
		System.out.println("-----LIBRO----");
		System.out.println(a);
		System.out.println(a.toCSV());

		// ejem revista

		System.out.println("-----REVISTA----");
		Revista r1 = new Revista("R001", "Careta", 2026, false, 202, "Abril");
		System.out.println(r1);
		System.out.println(r1.toCSV());
		System.out.println("Título de revista r1: " + r1.getTitulo());

		// ejem pelicula

		System.out.println("-----PELICULA----");
		Pelicula p1 = new Pelicula("P001", "ET", 2000, true, "Steven Spielberg", 180);
		System.out.println("p1.toString " + p1.toString());
		System.out.println(p1.toCSV());

		// socios
		Socio s1 = new Socio("S001", "luis Villar", "luis@gmail.com");
		Socio s2 = new Socio("S001", "Maria", "maria@gmail.com");

		System.out.println(p1.hashCode());
		System.out.println(a.hashCode());

		System.out.println("a.equals(b): " + a.equals(b)); // true
		System.out.println("a.equals(c): " + a.equals(c)); // false
		System.out.println("hashCode iguales: " + (a.hashCode() == b.hashCode())); // true

		System.out.println("=====SOCIOS=====");
		System.out.println("socio1: " + s1);
		System.out.println("socio2: " + s2);
		System.out.println("s1.equals(s2): " + s1.equals(s2));
		System.out.println("socio(hashCode): " + (s1.hashCode() == s2.hashCode()));
		System.out.println(s1.toCSV());

		// prestamo
		System.out.println("=====PRESTAMO=====");
		Prestamo pr1 = new Prestamo(a, s1, LocalDate.now());
		System.out.println(pr1);
		System.out.println(pr1.toCSV());
		System.out.println(pr1.estaActivo());
		System.out.println("ver getSocio(); :" + pr1.getSocio());
		System.out.println("ver equals(); :" + pr1.equals(pr1));

		// PRESTAMO
		System.out.println("======PRESTAMO COMPLETO=======");
		Libro l = new Libro("L010", "Cien años de Soledad", 1967, true, "García Marquez", 471);
		Socio s = new Socio("S010", "Carlos Ruiz", "Carlos@gmail.com");

		// 1. Crear préstamo de hace 30 días (libro → 21 días → venció hace 9)
		Prestamo p = new Prestamo(l, s, LocalDate.now().minusDays(30));// resta el numero pasado como argumento en dias
																		// y ajusta el mes automaticamente

		System.out.println("--- ANTES DE DEVOLVER ---");
		System.out.println("toString: " + p);
		System.out.println("toCSV: " + p.toCSV());
		System.out.println("estaActivo: " + p.estaActivo());
		System.out.println("estaVencido :" + p.estaVencido());
		System.out.println("diasRetraso: " + p.diasRetraso());
		System.out.println("Recurso disponible: " + l.isDisponible());

		// DEVOLVER(hoy)
		System.out.println("======DESPUES DE DEVOLVER======");
		p.devolver(LocalDate.now());// llamada a actualizar los datos al devolver un recurso
		System.out.println("toString: " + p);
		System.out.println("toCSV: " + p.toCSV());
		System.out.println("estaActivo: " + p.estaActivo());
		System.out.println("estaVencido :" + p.estaVencido());
		System.out.println("diasRetraso: " + p.diasRetraso());
		System.out.println("Recurso disponible: " + l.isDisponible());
		// intentamos devolver el recurso nuevamente
		try {
			p.devolver(LocalDate.now());
			System.out.println("ERROR: no aviso");
		} catch (IllegalStateException e) {
			System.out.println("OK: mostramos el mensage de throw new Illegal.. de Prestamo-> " + e.getMessage());

		}

		// PRUEBA DE EXCEPCION
		System.out.println("====== PRUEBA DE MI EXCEPCION======");
		try {
			throw new PrestamoNoPermitidoException("Prueba de excepcion propia");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("Capturada: " + e.getMessage());
		}

		// PRUEBAS GestorBiblioteca
		GestorBiblioteca gestor = new GestorBiblioteca();
		System.out.println("=====PRUEBAS GESTORBIBLIOTECA=====");
		System.out.println("Catálogo vacio: " + gestor.getCatalogo().isEmpty());
		System.out.println("Socios vacios: " + gestor.getSocios().isEmpty());
		System.out.println("Préstamos vacios: " + gestor.getPrestamos().isEmpty());

		// dar de alta un recurso y guardamos en map
		System.out.println("ALTA DE RECURSOS");
		System.out.println("ALTA DE LIBRO");
		String cod = gestor.altaLibro("Primavera", 1997, "Desconocido", 198);
		System.out.println("alta de libro: " + gestor.getCatalogo());
		System.out.println("Ver codigo de libro: " + cod);
		System.out.println("valor del objeto dentro del map: " + gestor.getCatalogo().get(cod));
		Recurso rr = gestor.getCatalogo().get(cod);
		System.out.println("toString: " + rr);

		System.out.println("Catálogo vacio: " + gestor.getCatalogo().isEmpty());// false
		// alta de Revista
		System.out.println("ALTA DE REVISTA");
		gestor.altaRevista("Cosas", 2026, 69, "Octubre");
		System.out.println("map catálogo: " + gestor.getCatalogo());
		System.out.println("nro de elementos del map catálogo: " + gestor.getCatalogo().size());

		// alta de Revista
		System.out.println("ALTA DE PELICULA");
		gestor.altaPelicula("ET", 1980, "Spielberg", 180);
		System.out.println("map catálogo: " + gestor.getCatalogo());
		System.out.println("nro de elementos del map catálogo: " + gestor.getCatalogo().size());

		// ALTA DE SOCIOS
		System.out.println("=====ALTA DE SOCIOS=====");
		System.out.println("=====ANTES DE ALTA=====");
		System.out.println("ver map de socios: " + gestor.getSocios().isEmpty());
		System.out.println("nros de socios: " + gestor.getSocios().size());
		System.out.println("=====DESPUES DE ALTA=====");

		gestor.altaSocio("Luis", "luis@gmail.com");
		System.out.println("ver map de socios: " + gestor.getSocios().isEmpty());
		System.out.println("nros de socios: " + gestor.getSocios().size());
		System.out.println("ver socios de map: " + gestor.getSocios());
		System.out.println("======CREACION MANUAL DE SOCIO=====");
		Socio soc1 = new Socio("z001", "prueba manual", "prueba.@gmail.com");
		System.out.println("Imprime soc1: " + soc1);

		// PRUEBA DE BUSQUEDA POR TITULO
		System.out.println("=====BUSQUEDA POR TITULO=====");
		System.out.println("Agregamos libros");
		gestor.altaLibro("Principe Feliz", 1999, "Desconocido", 267);
		gestor.altaLibro("Principito", 2022, "Desconocido", 167);
		// ver elementos del map
		System.out.println("map catálogo: " + gestor.getCatalogo());
//		System.out.println("ver coincidencias de titulos: "+ gestor.busquedaPorTitulo("PrI"));
		int cont = 1;
		for (Recurso r : gestor.buscarPorTitulo("PrI")) {
			System.out.println(cont + " :" + r);
			cont++;
		}
		System.out.println("Coincidencias: " + gestor.buscarPorTitulo("PrI").size());
		// PRUEBA DE ELEMENTOS DEL MAP: CLAVE-VALOR
		System.out.println("=====ELEMENTOS CLAVE-VALOR DEL DICCIONARIO=====");
		System.out.println("CLAVES DEL MAP: " + gestor.getCatalogo().keySet());// devuelve los codigos del catalogo
		System.out.println("VALUES DEL MAP" + gestor.getCatalogo().values());// devuelve los codigos del catalogo

		// PRUEBA DE LISTA ORDENANDA(TITULOS)
		System.out.println("=====LISTA POR TITULOS=====");
		System.out.println("Lista: " + gestor.listarCatalogo());

		for (Recurso lt : gestor.listarCatalogo()) {
			System.out.println("• " + lt);
		}

		// PRUEBA DE PRESTAMOS
		System.out.println("=====PRUEBA DE PRESTAMOS=====");
		// preparar datos
		GestorBiblioteca g = new GestorBiblioteca();
		System.out.println("la lista está vacía? :" + g.getPrestamos().isEmpty());
		System.out.println("Lista prestamos con elementos: " + g.getPrestamos());

		String l1 = g.altaLibro("Trilce", 1900, "Cesar Vallejo", 457);
		String l2 = g.altaLibro("Cien años", 1967, "García Márquez", 471);
		String l3 = g.altaLibro("Primavera", 1997, "Desconocido", 198);
		String l4 = g.altaLibro("Principito", 2022, "Desconocido", 167);
		String s1a = g.altaSocio("Ana", "ana@mail.com");
		String s2b = g.altaSocio("Luis", "luis@mail.com");

		System.out.println("codigo de socio s1a: " + s1a);
		System.out.println("codigo de recurso l2: " + l2);

		// prestamo correcto
		try {
			Prestamo prest = g.prestar(l1, s1a);
			System.out.println("OK préstamo: " + prest);
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}
		// probar disponibilidad
		System.out.println("Está disponible el libro: " + g.getCatalogo().get(l1));// false

		// prueba de recurso ya prestado
		try {
			g.prestar(l1, s1a);
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// recurso inexistente
		try {
			g.prestar("L999", s1a);
			System.out.println("ERROR: debió fallar");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// socio inexistente
		try {
			g.prestar(l2, "S999");
			System.out.println("ERROR: debió fallar");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// socio con 3 préstamos activos
		try {
			g.prestar(l2, s1a); // 2º préstamo de s1
			g.prestar(l3, s1a); // 3º préstamo de s1
			g.prestar(l4, s1a); // 4º → debe fallar
			System.out.println("ERROR: debió fallar");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("OK error esperado: " + e.getMessage());
		}

		// prueba de socio con recurso vencido
		System.out.println("======CREAMOS RECURSO Y SOCIO MANUALMENTE=====");
		Libro libroVencido = new Libro("L100", "Libro viejo", 2000, true, "Autor", 100);
		Socio socioVencido = new Socio("S100", "Pedro", "pedro@mail.com");
		// forma 1 de mostrar
		System.out.println("=====objetos de lista catalogo antes de meter el recurso======");
		g.getCatalogo().forEach((codi, rec) -> {
			System.out.println("♥ " + codi + rec);
		});
		// forma 2 de mostrar
		for (Recurso r : g.getCatalogo().values()) {
			System.out.println("• " + r);
		}
		System.out.println("Objetos del catalogo: " + g.getCatalogo());

		// metemos a 'catalogo' los recursos con put()

		System.out.println("====RECURSO Y SOCIO METIDOS MANUALMENTE=====");
		g.getCatalogo().put("L100", libroVencido);
		g.getSocios().put("S100", socioVencido);

		// verificamos recursos ingresados del catálogo
		System.out.println("=======VERIFICAMOS EN catalogo=========");
		for (Recurso r : g.getCatalogo().values()) {
			System.out.println("• " + r);
		}
		// verificamso socio ingresados
		System.out.println("=======VERIFICAMOS EN socios=========");
		for (Socio ss : g.getSocios().values()) {
			System.out.println("• " + ss);
		}
		// Creamos prestamos vencidos
		System.out.println("======REALIZAMOS PRESTAMOS VENCIDOS(FECHAS PASADAS)======");
		Prestamo pVencido = new Prestamo(libroVencido, socioVencido, LocalDate.now().minusDays(30));
		System.out.println("ver disponibilidad: " + pVencido.estaActivo());
		System.out.println("ver si esta vencido la fecha de prestamo: " + pVencido.estaVencido());

		// metemos el prestamo manual a la lista de prestamos
		g.getPrestamos().add(pVencido);

		System.out.println("=====LISTA DE PRESTAMOS=====");
		for (Prestamo pp : g.getPrestamos()) {
			System.out.println("• " + pp);
		}

		// ver prestamos vencidos(probando nuevo metodo)
		System.out.println("prestamosvencidos usando listaPrestamosVencidos(): " + g.listarPrestamosVencidos());

		// probamos prestar a un socio(S100) con un recurso vencido
		System.out.println("======PRESTANDO A SOCIO CON RECURSO VENCIDO=====");
		// crear un recurso
		String codLibro = g.altaLibro("Probando", 1900, "Anónimo", 450);
		System.out.println("ver codLibro: " + codLibro);
		try {
			g.prestar(codLibro, "S100");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// DEVOLUCIONES
		System.out.println("=====DEVOLUCIONES====");
		// devolver recurso prestado a tiempo
		try {
			Prestamo prestDevuelto1 = g.devolver("L001");
			System.out.println("OK, devuelto: " + prestDevuelto1);
			System.out.println("Retraso; " + prestDevuelto1.diasRetraso() + " días");
			System.out.println("Recurso ocupado: " + prestDevuelto1.estaActivo());
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// Devolver un recurso que no este prestado
		try {
			g.devolver("L001");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// devolver recurso que no existe
		try {
			g.devolver("L290");
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// Devolver un recurso vencido con retrazo
		System.out.println("=====listar prestamos vencidos=====");
		for (Prestamo pres : g.listarPrestamosVencidos()) {
			System.out.println("• Préstamo vencido; " + pres);
		}
		// devolver prestamo vencido
		try {
			Prestamo recurVencido = g.devolver("L100");
			System.out.println("Prestamo vencido: " + recurVencido);
		} catch (PrestamoNoPermitidoException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		System.out.println("=====GENERAR INFORME DE VENCIDOS=====");

		try {
			Persistencia.generarInformeVencidos(g.listarPrestamosVencidos());
		} catch (IOException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// CREAMOS UN PRESTAMO VENCIDO
		Libro libV = new Libro("L157", "LibroCreado Manual", cont, true, "Anónimo", 300);
		System.out.println("Se creo el recurso: " + libV);

		// Lo metemos a catalogo
		g.getCatalogo().put("L157", libV);
		System.out.println("Ver recursos del catálogo");
		for (Recurso x : g.getCatalogo().values()) {
			System.out.println("• " + x);
		}

		// generar préstamo vencido
		Prestamo pV = new Prestamo(libV, socioVencido, LocalDate.now().minusDays(30));
		System.out.println("Recurso prestado: " + pV);
		System.out.println("Días de retrazo: " + pV.diasRetraso());

		g.getPrestamos().add(pV);

		// Volver a generar informe de vencidos
		try {
			Persistencia.generarInformeVencidos(g.listarPrestamosVencidos());
		} catch (IOException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// PERSISTENCIA: GUARDAR RECURSOS
		System.out.println("====GUARDAR RECURSOS====");
		try {
			Persistencia.guardarRecursos(g.getCatalogo());
			System.out.println("Guardado correctamente");
		} catch (Exception e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// PROBAR CARGAR RECURSOS
		System.out.println("====PROBAR CARGAR RECURSOS=====");
		GestorBiblioteca g1 = new GestorBiblioteca();// nuevo gestor g1
		GestorBiblioteca g2 = new GestorBiblioteca();// nuevo gestor g2
		System.out.println("Ver cantidad de elemento dentro del catálogo del g.1: " + g1.getCatalogo().size());
		System.out.println("Ver cantidad de elemento dentro del catálogo del g.2: " + g2.getCatalogo().size());
		try {
			Persistencia.cargarRecursos(g1.getCatalogo());
			Persistencia.cargarRecursos(g2.getCatalogo());
			System.out.println("Ver cantidad de elemento dentro del catálogo del g.21: " + g1.getCatalogo().size());
			System.out.println("Ver cantidad de elemento dentro del catálogo del g.2: " + g2.getCatalogo().size());
		} catch (IOException e) {
			System.out.println("ERROR: " + e.getMessage());
		}

		// catalogo de g1
		System.out.println("=====lista de catalogo de g1=====");
		for (Recurso gg : g1.listarCatalogo()) {
			System.out.println("•´" + gg);
		}
		// catalogo de g2
		System.out.println("=====lista de catalogo de g2=====");// lista ordenada por titulo
		for (Recurso gg : g2.listarCatalogo()) {
			System.out.println("•´" + gg);
		}

		System.out.println("=====map de catalogo de g2====="); // map
		for (Recurso gg : g2.getCatalogo().values()) {
			System.out.println("•´" + gg);
		}
		
		System.out.println("PRUEBA DE SOCIOS");
		//guardar socios
		System.out.println("guardar socios");
		System.out.println("número de socios: "+g1.getSocios().size());
		System.out.println("número de socios: "+g1.getSocios().size());
		try {
			Persistencia.guardarSocios(g1.getSocios());
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		
		//dar de alta socios con gestor g1
		
		g1.altaSocio("Miguel", "miguel@gmail.com");
		g1.altaSocio("jaime", "jaime@gmail.com");
		g1.altaSocio("Luis", "Luis@gmail.com");
		g1.altaSocio("Delia", "Delia@gmail.com");
		
		for (Socio ss : g1.getSocios().values()) {
			System.out.println(". "+ss);
		}
		System.out.println("socios: "+g1.getSocios().size());
		//guardamos socios
		try {
			Persistencia.guardarSocios(g1.getSocios());
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		
		//cargamos socios g2
		System.out.println("ver socios de gestor g2 antes de cargar desde socios.cvs: "+g2.getSocios().size());
		try {
			Persistencia.cargarSocios(g2.getSocios());
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		System.out.println("ver socios de gestor g2 despyes de cargar: "+g2.getSocios().size());
		for (Socio ss  : g2.getSocios().values()) {
			System.out.println("• "+ss);
		}
		try {
			Persistencia.guardarSocios(g.getSocios());   // incluye S100
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		//GUARDAR PRESTAMOS
		System.out.println("===== GUARDAR PRÉSTAMOS =====");
		try {
			Persistencia.guardarPrestamos(g.getPrestamos());
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		System.out.println("Guardados: " + g.getPrestamos().size());

		System.out.println("===== CARGAR PRÉSTAMOS =====");
		// Para cargar, necesitas un gestor con catálogo y socios ya cargados
		GestorBiblioteca g4 = new GestorBiblioteca();
		try {
			Persistencia.cargarRecursos(g4.getCatalogo());   // primero recursos
			Persistencia.cargarSocios(g4.getSocios());       // luego socios
			Persistencia.cargarPrestamos(g4.getPrestamos(), g4.getCatalogo(), g4.getSocios());  // luego préstamos
		} catch (IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}
		

		System.out.println("Cargados: " + g4.getPrestamos().size());
		for (Prestamo pr : g4.getPrestamos()) {
		    System.out.println(pr);
		}
		
		System.out.println("Recursos en g4: " + g4.getCatalogo().keySet());
		System.out.println("Socios en g4: " + g4.getSocios().keySet());
	}
}
