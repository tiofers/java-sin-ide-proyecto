// Importa la clase Scanner para leer desde teclado
import java.util.Scanner;

// Define la clase pública (el archivo debe llamarse FichaVehiculo.java)
public class FichaVehiculo {

    // Método principal: punto de entrada de la app
    public static void main(String[] args) {

        // Crea el lector de entradas estándar (teclado)
        Scanner sc = new Scanner(System.in);

        // Declara variables solicitadas (String e int)
        String marca, modelo, cilindrada, combustible;
        int capacidad;

        // Pide y lee los datos
        System.out.print("Ingrese la marca: ");
        marca = sc.nextLine();

        System.out.print("Ingrese el modelo: ");
        modelo = sc.nextLine();

        System.out.print("Ingrese la cilindrada: ");
        cilindrada = sc.nextLine();

        System.out.print("Ingrese el tipo de combustible: ");
        combustible = sc.nextLine();

        System.out.print("Ingrese la capacidad en pasajeros: ");
        capacidad = sc.nextInt();

        // Muestra resultados con el formato pedido
        System.out.println("\nLa marca que ha ingresado es: " + marca);
        System.out.println("El modelo que ha ingresado es: " + modelo);
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada);
        System.out.println("El tipo de combustible es: " + combustible);
        System.out.println("Tiene una capacidad de " + capacidad + " pasajeros.");

        // Cierra el Scanner
        sc.close();
    }
}
