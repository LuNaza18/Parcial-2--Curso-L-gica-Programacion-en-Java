package Biblioteca;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        String opcion;

        do {

            generarRenglonL();

            System.out.println("      BIBLIOTECA PERSONAL");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Salir");

            generarRenglonL();

            System.out.print("Ingrese una opción: ");
            opcion = scanner.nextLine();

            generarRenglonL();

            switch(opcion) {

                case "1":

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine().trim();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine().trim();

                    System.out.print("Año de publicación: ");
                    int anio = obtenerInt();
                    scanner.nextLine();

                    System.out.print("Género: ");
                    String genero = scanner.nextLine().trim();

                    if(titulo.isBlank() || autor.isBlank() || genero.isBlank()) {

                        System.out.println("No se permiten campos vacíos.");
                        break;
                    }

                    if(anio < 1000 || anio > 2026) {

                        System.out.println("Año de publicación inválido.");
                        break;
                    }

                    Libro libro = new Libro(
                            titulo,
                            autor,
                            anio,
                            genero
                    );

                    biblioteca.agregarLibro(libro);

                    break;

                case "2":

                    biblioteca.listarLibros();

                    break;

                case "3":

                    System.out.print("Ingrese título a buscar: ");
                    String tituloBuscar = scanner.nextLine();

                    biblioteca.buscarLibro(tituloBuscar);

                    break;

                case "4":

                    System.out.print("Ingrese título a eliminar: ");
                    String tituloEliminar = scanner.nextLine();

                    biblioteca.eliminarLibro(tituloEliminar);

                    break;

                case "5":

                    System.out.println("Saliendo del programa...");
                    generarRenglonL();

                    break;

                default:

                    System.out.println("Opción inválida.");
            }

            if(!opcion.equals("5")) {
                pausarPantalla();
            }

        } while(!opcion.equals("5"));

        scanner.close();
    }

    // Validación de enteros
    private static int obtenerInt() {

        int valor = 0;
        boolean correcto = false;

        while(!correcto) {

            try {

                valor = scanner.nextInt();
                correcto = true;

            } catch(InputMismatchException e) {

                System.out.println("Debe ingresar un número.");
                scanner.next();
                System.out.print("Ingrese nuevamente: ");
            }
        }

        return valor;
    }

    public static void generarRenglonL() {

        System.out.println("____________________________");
    }

    public static void generarRenglonC() {

        System.out.println("____________");
    }

    public static void pausarPantalla() {

        generarRenglonL();
        System.out.println("Presione ENTER para continuar...");
        scanner.nextLine();
    }
}