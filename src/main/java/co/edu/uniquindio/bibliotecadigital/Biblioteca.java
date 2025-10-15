package co.edu.uniquindio.bibliotecadigital;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    // Instancia única - SINGLETON
    private static Biblioteca instancia;

    private String nombre;
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;

    private Biblioteca() {
        this.nombre = "Biblioteca Digital Uniquindio";
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }

    public static Biblioteca getInstancia() {
        if (instancia == null) {
            instancia = new Biblioteca();
        }
        return instancia;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro.getTitulo());
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }

    public Prestamo realizarPrestamo(String idUsuario, String isbnLibro) {
        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(isbnLibro);

        if (usuario != null && libro != null && usuario.puedePrestar() && libro.isDisponible()) {
            Prestamo prestamo = new Prestamo(
                    "P" + (prestamos.size() + 1),
                    usuario,
                    libro
            );
            prestamos.add(prestamo);
            usuario.prestarLibro(libro);
            return prestamo;
        }
        System.out.println("No se pudo realizar el préstamo");
        return null;
    }

    public void devolverLibro(String codigoPrestamo) {
        Prestamo prestamo = buscarPrestamo(codigoPrestamo);
        if (prestamo != null && prestamo.isActivo()) {
            prestamo.devolverLibro();
            prestamo.getUsuario().devolverLibro(prestamo.getLibro());
        }
    }

    private Usuario buscarUsuario(String id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private Libro buscarLibro(String isbn) {
        return libros.stream()
                .filter(l -> l.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    private Prestamo buscarPrestamo(String codigo) {
        return prestamos.stream()
                .filter(p -> p.getCodigoPrestamo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    public String getNombre() { return nombre; }
    public List<Libro> getLibros() { return new ArrayList<>(libros); }
    public List<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }
    public List<Prestamo> getPrestamos() { return new ArrayList<>(prestamos); }
}