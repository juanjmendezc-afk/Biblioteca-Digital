package co.edu.uniquindio.bibliotecadigital;

import java.util.ArrayList;
import java.util.List;

public class UsuarioEstudiante implements Usuario {
    private String id;
    private String nombre;
    private String telefono;
    private List<Libro> librosPrestados;
    private final int LIMITE_PRESTAMOS = 3;

    public UsuarioEstudiante(String id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.librosPrestados = new ArrayList<>();
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public String getTelefono() { return telefono; }

    @Override
    public int getLimitePrestamos() { return LIMITE_PRESTAMOS; }

    @Override
    public void prestarLibro(Libro libro) {
        if (puedePrestar() && libro.isDisponible()) {
            librosPrestados.add(libro);
            System.out.println("Libro prestado a estudiante: " + libro.getTitulo());
        } else {
            System.out.println("No se puede prestar el libro. Límite alcanzado o libro no disponible.");
        }
    }
//
    @Override
    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
        System.out.println("Libro devuelto por estudiante: " + libro.getTitulo());
    }

    @Override
    public boolean puedePrestar() {
        return librosPrestados.size() < LIMITE_PRESTAMOS;
    }
}