package Caso3;
import java.util.Scanner;
import java.util.ArrayList;

public class SistemaVenta {
    private ArrayList<Producto> productos;
    private ArrayList<Venta> ventas;
    private Scanner scanner;

    public SistemaVenta() {
        productos = new ArrayList<>();
        ventas = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void agregarProductos() {
        System.out.print("¿Cuántos productos desea registrar? ");
        int n = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.println("\nProducto #" + (i + 1));
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Precio: ");
            double precio = scanner.nextDouble();

            System.out.print("Stock: ");
            int stock = scanner.nextInt();
            scanner.nextLine(); 

            productos.add(new Producto(nombre, precio, stock));
        }
        System.out.println("\n ✅Productos registrados correctamente.\n");
    }

    public void mostrarProductos() {
        System.out.println("\n Lista de productos:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
    public void realizarVenta() {
        System.out.print("\nIngrese el nombre del producto a vender: ");
        String nombre = scanner.nextLine();

        System.out.print("Cantidad a vender: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        try {
            for (Producto p : productos) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    Venta v = new Venta(p, cantidad);
                    ventas.add(v);
                    System.out.println("✅ " + v);
                    return;
                }
            }
            System.out.println("❌ Producto no encontrado.");
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
}
    public void menu() {	
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE VENTAS EN LÍNEA ===");
            System.out.println("1. Registrar productos");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Realizar venta");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1 -> agregarProductos();
                case 2 -> mostrarProductos();
                case 3 -> realizarVenta();
                case 4 -> System.out.println(" Saliendo del sistema...");
                default -> System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 4);
    }
}

