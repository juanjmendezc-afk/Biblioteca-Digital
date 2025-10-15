package co.edu.uniquindio.bibliotecadigital;

public class Main {
    public static void main(String[] args) {
        // Obtener la instancia única de Biblioteca (SINGLETON)
        Biblioteca biblioteca = Biblioteca.getInstancia();

        Libro libro1 = new Libro.Builder("ISBN-001", "Satanas")
                .autor("Mario Mendoza")
                .añoPublicacion(1967)
                .editorial("Sudamericana")
                .build();

        Libro libro2 = new Libro.Builder("ISBN-002", "El Quijote")
                .autor("Miguel de Cervantes")
                .añoPublicacion(1605)
                .build();

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);

        // Crear usuarios usando FACTORY METHOD
        Usuario estudiante = UsuarioFactory.crearUsuario(
                "estudiante", "U001", "Juan Pérez", "3001234567"
        );

        Usuario profesor = UsuarioFactory.crearUsuario(
                "profesor", "P001", "María García", "3007654321"
        );

        biblioteca.registrarUsuario(estudiante);
        biblioteca.registrarUsuario(profesor);

        System.out.println("\n=== REALIZANDO PRÉSTAMOS ===");

        Prestamo prestamo1 = biblioteca.realizarPrestamo("U001", "ISBN-001");
        Prestamo prestamo2 = biblioteca.realizarPrestamo("P001", "ISBN-002");

        System.out.println("\n=== DEVOLVIENDO LIBROS ===");

        biblioteca.devolverLibro("P1");

        System.out.println("\n=== ESTADO FINAL ===");
        System.out.println("Total libros: " + biblioteca.getLibros().size());
        System.out.println("Total usuarios: " + biblioteca.getUsuarios().size());
        System.out.println("Total préstamos: " + biblioteca.getPrestamos().size());
    }
}