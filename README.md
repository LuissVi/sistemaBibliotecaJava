# SistemaBiblioteca

Aplicación de consola en Java para gestionar los préstamos de una biblioteca.

## Descripción

Permite dar de alta recursos (libros, revistas y películas) y socios, prestar y devolver recursos, listar el catálogo, buscar por título, listar los préstamos activos, generar un informe de préstamos vencidos y persistir los datos en ficheros CSV.

## Requisitos

- **Java JDK 11 o superior** (recomendado Java 17 LTS).
- **Eclipse IDE** (o cualquier IDE de Java, o la línea de comandos).
- **Sistema operativo:** Windows, Linux o macOS (Java es multiplataforma).
- **No se necesitan librerías externas:** solo la biblioteca estándar de Java.

## Cómo ejecutar

### Desde Eclipse (recomendado)

1. Abrir Eclipse.
2. **File → Open Projects from File System...** (o **File → Import → Existing Projects into Workspace**).
3. Seleccionar la carpeta del proyecto `SistemaBiblioteca`.
4. Abrir `src/biblioteca/app/Main.java`.
5. Ejecutar con **Run → Run** (o `Ctrl+F11`).

# Estructura del proyecto
```
SistemaBiblioteca/
├── src/
│   └── biblioteca/
│       ├── app/            → Interfaz de usuario (Main, Prueba)
│       ├── modelo/         → Clases del modelo (Recurso, Libro, Revista, Pelicula, Socio, Prestamo)
│       ├── servicio/       → Lógica de negocio (GestorBiblioteca)
│       ├── persistencia/   → Lectura/escritura de CSV (Persistencia)
│       ├── excepciones/    → Excepción propia (PrestamoNoPermitidoException)
│       └── interfaz/       → Interfaz Exportable
├── docs/                   → Informe del proyecto
├── recursos.csv            → Datos (se genera al salir)
├── socios.csv              → Datos (se genera al salir)
├── prestamos.csv           → Datos (se genera al salir)
├── informe_AAAA-MM-DD.txt  → Informe de vencidos (se genera con la opción 8)
└── README.md               → Este fichero
```
# Uso
Al arrancar la aplicación muestra un menú con 9 opciones:

1. Dar de alta un recurso
2. Listar catálogo
3. Buscar por título
4. Dar de alta un socio
5. Prestar
6. Devolver
7. Listar préstamos activos
8. Generar informe
9. Salir
Opción:

## Reglas de negocio
```
• No se puede prestar un recurso que no esté disponible.
• Un socio puede tener como máximo 3 préstamos activos a la vez.
• Un socio con algún préstamo vencido no puede sacar nuevos recursos hasta que lo devuelva.
```

##Ficheros de datos
```
Los datos se guardan en la raíz del proyecto:
• recursos.csv: catálogo de recursos.
• socios.csv: socios.
• prestamos.csv: préstamos.
• informe_AAAA-MM-DD.txt: informe de vencidos (se genera con la opción 8).
```

# Documentación

El informe completo del proyecto está en: [informeProyectoSistemaBiblioteca.pdf](informeProyectoSistemaBiblioteca.pdf).

# Autor
```
• Nombre: Luis Villar
```



