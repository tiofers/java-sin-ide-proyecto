README.md – Proyecto Java sin IDE
1. Nombre del proyecto

java-sin-ide-proyecto

2. Objetivo

Demostrar la creación, compilación y ejecución de programas Java utilizando únicamente un editor de texto plano y la consola de comandos, sin IDE. Se desarrollaron dos programas básicos:

FichaVehiculo.java – solicita datos de un vehículo.

NombreEdad.java – solicita nombre y edad del usuario.

3. Preparación del entorno

Descargar e instalar JDK 8 desde: Oracle JDK8
.

Configurar variable de entorno PATH para ejecutar javac y java desde cualquier carpeta.

Crear carpeta de trabajo:

Windows: C:\Users\TU_USUARIO\Desktop\java-sin-ide

Mac: /Users/TU_USUARIO/Desktop/java-sin-ide

Usar editor de texto simple (Bloc de notas o TextEdit en modo texto plano).

Abrir CMD/Terminal para compilar y ejecutar los programas.

4. Archivos del proyecto

FichaVehiculo.java

NombreEdad.java

5. Proceso de compilación y ejecución
Compilación
javac FichaVehiculo.java
javac NombreEdad.java


Resultado: creación de los archivos .class (bytecode para JVM).

Ejecución
java FichaVehiculo
java NombreEdad


Los programas solicitan datos y muestran la información ingresada en consola.

6. Documentación de cada línea de código

Ejemplo resumido para FichaVehiculo.java:

import java.util.Scanner; // Importa la clase Scanner para leer entradas por teclado
public class FichaVehiculo { // Clase principal
    public static void main(String[] args) { // Método principal
        Scanner sc = new Scanner(System.in); // Crea Scanner
        String marca, modelo, cilindrada, combustible; // Variables de texto
        int capacidad; // Variable numérica
        System.out.print("Ingrese la marca: "); marca = sc.nextLine(); // Solicita marca
        System.out.print("Ingrese el modelo: "); modelo = sc.nextLine(); // Solicita modelo
        System.out.print("Ingrese la cilindrada: "); cilindrada = sc.nextLine(); // Solicita cilindrada
        System.out.print("Ingrese el tipo de combustible: "); combustible = sc.nextLine(); // Solicita combustible
        System.out.print("Ingrese la capacidad en pasajeros: "); capacidad = sc.nextInt(); // Solicita capacidad
        System.out.println("\nLa marca que ha ingresado es: " + marca); // Muestra marca
        System.out.println("El modelo que ha ingresado es: " + modelo); // Muestra modelo
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada); // Muestra cilindrada
        System.out.println("El tipo de combustible es: " + combustible); // Muestra combustible
        System.out.println("Tiene una capacidad de " + capacidad + " pasajeros."); // Muestra capacidad
        sc.close(); // Cierra Scanner
    }
}


Lo mismo se aplica para NombreEdad.java, documentando cada línea con comentarios.

7. Requerimientos
Funcionales

Solicitar datos por teclado (vehículo y usuario).

Mostrar los datos ingresados en consola.

No funcionales

Compilación con javac sin IDE.

Ejecución en JVM (java).

Código documentado línea por línea.

Organización y seguimiento en GitHub.

8. Historias de usuario

HU1: Como usuario quiero ingresar los datos de mi vehículo para registrar la información.

HU2: Como usuario quiero ingresar mi nombre y edad para que el sistema muestre mis datos personales.

HU3: Como docente, quiero que el código esté comentado línea por línea para evaluar el aprendizaje del estudiante.

9. Cronograma inicial
Semana	Actividad
1	Instalación de JDK y configuración del entorno
2	Creación de carpeta de trabajo y programas Java
3	Compilación y ejecución en consola
4	Documentación en GitHub (README, historias, requisitos)
5	Elaboración del informe final y entrega
10. Referencias

Apunte Semana 3 – Conceptos de compilación y JVM.

Oracle JDK 8