package co.edu.uniquindio.bibliotecadigital;

public interface Usuario {
    String getId();
    String getNombre();
    String getTelefono();
    int getLimitePrestamos();
    void prestarLibro(Libro libro);
    void devolverLibro(Libro libro);
    boolean puedePrestar();
}