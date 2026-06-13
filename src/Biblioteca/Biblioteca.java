package Biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Libro> listaLibros;

    public Biblioteca() {
        listaLibros = new ArrayList<>();
    }

    // Agregar libro
    public void agregarLibro(Libro libro) {

        if (libro == null) {
            System.out.println("Error: libro inválido.");
            return;
        }

        // Validar título
        if (libro.getTitulo().isBlank()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }

        // Validar autor
        if (libro.getAutor().isBlank()) {
            System.out.println("El autor no puede estar vacío.");
            return;
        }

        // Validar género
        if (libro.getGenero().isBlank()) {
            System.out.println("El género no puede estar vacío.");
            return;
        }

        // Validar año
        if (libro.getAnioPublicacion() <= 0) {
            System.out.println("El año de publicación es inválido.");
            return;
        }

        // Verificar duplicados
        if (buscarLibroPorTitulo(libro.getTitulo()) != null) {
            System.out.println("Ya existe un libro con ese título.");
            return;
        }

        listaLibros.add(libro);
        System.out.println("Libro agregado correctamente.");
    }

    // Listar libros
    public void listarLibros() {

        if (listaLibros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("\nLISTA DE LIBROS");
        System.out.println("Cantidad de libros: " + listaLibros.size());

        for (Libro libro : listaLibros) {
            System.out.println(libro);
        }
    }

    // Buscar libro por título
    public void buscarLibro(String titulo) {

        boolean encontrado = false;

        for (Libro libro : listaLibros) {

            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {

                if (!encontrado) {
                    System.out.println("\nLibros encontrados:");
                }

                System.out.println(libro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún libro.");
        }
    }

    // Eliminar libro
    public void eliminarLibro(String titulo) {

        Libro libroEliminar = buscarLibroPorTitulo(titulo);

        if (libroEliminar != null) {

            listaLibros.remove(libroEliminar);
            System.out.println("Libro eliminado correctamente.");

        } else {

            System.out.println("Libro no encontrado.");
        }
    }

    // Método privado para buscar por título exacto
    private Libro buscarLibroPorTitulo(String titulo) {

        for (Libro libro : listaLibros) {

            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }

        return null;
    }
}