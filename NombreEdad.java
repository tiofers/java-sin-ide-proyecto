// Importa la librería Scanner para leer desde teclado
import java.util.Scanner;

// Clase principal (el archivo debe llamarse NombreEdad.java)
public class NombreEdad {

    // Método principal: punto de inicio de ejecución
    public static void main(String[] args) {
        // Crear el lector de entradas desde teclado
        Scanner sc = new Scanner(System.in);

        // Pedir el nombre al usuario
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine(); // Lee la línea completa

        // Pedir la edad al usuario
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt(); // Lee un número entero

        // Mostrar en pantalla los datos ingresados
        System.out.println("\nDatos ingresados:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");

        // Cerrar el Scanner
        sc.close();
    }
}
