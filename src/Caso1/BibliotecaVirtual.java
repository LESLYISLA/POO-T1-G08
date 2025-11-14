package Caso1;

import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BibliotecaVirtual {
    
    private static List<Libro> inventario = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in); 

    public static void main(String[] args) {
        System.out.println(">>> SISTEMA DE REGISTRO DE BIBLIOTECA VIRTUAL <<<");
        
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. REGISTRAR NUEVO LIBRO");
            System.out.println("2. VISUALIZAR INVENTARIO COMPLETO");
            System.out.println("3. SALIR DEL PROGRAMA");
            System.out.print("***ELIJA UNA OPCIÓN*** : ");
            
            String opcion = scanner.nextLine().trim().toUpperCase();
            
            switch (opcion) {
                case "1":
                    registrarLibroManual();
                    break;
                case "2":
                    mostrarInventario();
                    break;
                case "3":
                    System.out.println("\n>>> FIN DEL PROGRAMA <<<");
                    continuar = false; 
                    break;
                default:
                    System.out.println("\nOPCIÓN NO VÁLIDA. INTENTE DE NUEVO.");
            }
        }
        
        scanner.close(); 
    }


    public static void registrarLibroManual() {
        try {
            System.out.println("\n--- 1. DATOS DEL AUTOR ---");
            String nombreAutor = pedirString("NOMBRE DEL AUTOR: ");
            String apellidoAutor = pedirString("APELLIDO DEL AUTOR: ");
            int anoNacimientoAutor = pedirEntero("AÑO DE NACIMIENTO DEL AUTOR: ");
            Autor autor = new Autor(nombreAutor, apellidoAutor, anoNacimientoAutor);

            System.out.println("\n--- 2. DATOS DEL LIBRO ---");
            String titulo = pedirStringPermitirVacio("TÍTULO: "); 
            
            int anoPublicacion = pedirEntero("AÑO DE PUBLICACIÓN: ");
            
            Libro nuevoLibro;
            System.out.print("¿TIENE ISBN? (S/N): ");
            String respuestaISBN = scanner.nextLine().trim().toUpperCase();
            
            if (respuestaISBN.equals("S")) {
                String isbn = pedirStringPermitirVacio("ISBN: ");
                nuevoLibro = Libro.registrarLibro(titulo, autor, anoPublicacion, isbn); 
            } else {
                nuevoLibro = Libro.registrarLibro(titulo, autor, anoPublicacion); 
            }
            
            inventario.add(nuevoLibro);
            System.out.println("\n¡REGISTRO EXITOSO!");
            System.out.println("--- INFORMACIÓN DEL LIBRO REGISTRADO ---");
            System.out.println("Título: " + nuevoLibro.titulo + " | Autor: " + autor.getNombreCompleto());
            
        } catch (IllegalArgumentException e) {
            System.err.println("❌ ERROR DE REGISTRO: " + e.getMessage());
        }
    }
    
    public static void mostrarInventario() {
        System.out.println("\n==================================");
        System.out.println("INVENTARIO DE LIBROS REGISTRADOS (" + inventario.size() + " TOTAL)");
        System.out.println("==================================");
        
        if (inventario.isEmpty()) {
            System.out.println("NO SE REGISTRARON LIBROS.");
        } else {
            for (int i = 0; i < inventario.size(); i++) {
                System.out.println("\n--- LIBRO " + (i + 1) + " ---");
                inventario.get(i).mostrarInformacion();
            }
        }
    }
    
    
    private static String pedirStringPermitirVacio(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim(); 
    }
    
    private static String pedirString(String mensaje) {
        String input;
        do {
            System.out.print(mensaje);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("ESTE CAMPO NO PUEDE ESTAR VACÍO. INTENTE DE NUEVO.");
            }
        } while (input.isEmpty());
        return input;
    }

    private static int pedirEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("ENTRADA NO VÁLIDA. POR FAVOR, INGRESE UN NÚMERO ENTERO.");
                scanner.nextLine();
            }
        }
    }
}
