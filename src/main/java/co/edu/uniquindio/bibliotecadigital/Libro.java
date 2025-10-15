package co.edu.uniquindio.bibliotecadigital;

public class Libro {
    private final String isbn;
    private final String titulo;
    private final String autor;
    private final int añoPublicacion;
    private final String editorial;
    private final boolean disponible;

    // Constructor privado - solo el Builder puede usarlo
    private Libro(Builder builder) {
        this.isbn = builder.isbn;
        this.titulo = builder.titulo;
        this.autor = builder.autor;
        this.añoPublicacion = builder.añoPublicacion;
        this.editorial = builder.editorial;
        this.disponible = builder.disponible;
    }

    // BUILDER STATIC INNER CLASS
    public static class Builder {
        private String isbn;
        private String titulo;
        private String autor;
        private int añoPublicacion;
        private String editorial = "Desconocida";
        private boolean disponible = true;

        public Builder(String isbn, String titulo) {
            this.isbn = isbn;
            this.titulo = titulo;
        }

        public Builder autor(String autor) {
            this.autor = autor;
            return this;
        }

        public Builder añoPublicacion(int año) {
            this.añoPublicacion = año;
            return this;
        }

        public Builder editorial(String editorial) {
            this.editorial = editorial;
            return this;
        }

        public Builder disponible(boolean disponible) {
            this.disponible = disponible;
            return this;
        }

        public Libro build() {
            return new Libro(this);
        }
    }

    // Getters
    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAñoPublicacion() { return añoPublicacion; }
    public String getEditorial() { return editorial; }
    public boolean isDisponible() { return disponible; }
}