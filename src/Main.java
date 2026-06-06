import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> productos = new ArrayList<>();

        System.out.print("¿Cuántos productos desea registrar?: ");
        int cantidad = scanner.nextInt();

        scanner.nextLine();

        for (int i = 1; i <= cantidad; i++) {

            System.out.print("Ingrese el producto " + i + ": ");
            String producto = scanner.nextLine();

            productos.add(producto);
        }

        System.out.println("\nProductos registrados:");

        for (String producto : productos) {
            System.out.println("- " + producto);
        }

        System.out.println("\nCantidad de productos: " + productos.size());

        scanner.close();
    }
}