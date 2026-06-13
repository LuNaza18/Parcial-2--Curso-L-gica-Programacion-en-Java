package Biblioteca;

public class Libro {

    private String titulo;
    private String autor;
    private int anioPublicacion;
    private String genero;

    // Constructor
    public Libro(String titulo, String autor, int anioPublicacion, String genero) {

        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.genero = genero;
    }

    // Getters y Setters

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo.trim();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor.trim();
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero.trim();
    }

    @Override
    public String toString() {

        return "Libro [titulo=" + titulo
                + ", autor=" + autor
                + ", anioPublicacion=" + anioPublicacion
                + ", genero=" + genero + "]";
    }
}