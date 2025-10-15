package co.edu.uniquindio.bibliotecadigital;

import java.time.LocalDate;

public class Prestamo {
    private String codigoPrestamo;
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(String codigoPrestamo, Usuario usuario, Libro libro) {
        this.codigoPrestamo = codigoPrestamo;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = LocalDate.now().plusDays(15); // 15 días de préstamo
        this.activo = true;
    }

    public void devolverLibro() {
        this.activo = false;
        this.fechaDevolucion = LocalDate.now();
        System.out.println("Libro devuelto: " + libro.getTitulo());
    }

    public String getCodigoPrestamo() { return codigoPrestamo; }
    public Usuario getUsuario() { return usuario; }
    public Libro getLibro() { return libro; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public boolean isActivo() { return activo; }
}