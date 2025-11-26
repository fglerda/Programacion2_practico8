/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package excepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ManejoExcepciones {

    public static void divisionSegura(Scanner scanner) {
        System.out.println("\n--- 1. Division Segura ---");
        try {
            System.out.print("Ingrese el numerador (entero): ");
            // Manejamos la entrada del Scanner por si el usuario ingresa un texto en lugar de un número
            int numerador = scanner.nextInt(); 
            
            System.out.print("Ingrese el divisor (entero): ");
            int divisor = scanner.nextInt();

            // Esto puede lanzar ArithmeticException si divisor es 0
            int resultado = numerador / divisor; 
            System.out.println("Resultado de la division: " + resultado);

        } catch (ArithmeticException e) {
            // Se captura si el divisor es 0
            System.err.println("¡ERROR!: No se puede dividir por cero. Intente de nuevo.");
            // e.getMessage() devolvería / by zero
        } catch (InputMismatchException e) {
            // Se captura si el usuario ingresa un texto en lugar de un entero
            System.err.println("¡ERROR!: La entrada debe ser un numero entero valido.");
            scanner.next(); // Limpiar el buffer del scanner para evitar bucles
        }
    }

    public static void conversionSegura(Scanner scanner) {
        System.out.println("\n--- 2. Conversion de Cadena a Numero ---");
        System.out.print("Ingrese un texto para convertir a numero: ");
        // Aseguramos que se lea una línea completa si hay entradas previas
        if (scanner.hasNextLine()) {
             scanner.nextLine(); 
        }
        String texto = scanner.nextLine();

        try {
            // Esto puede lanzar NumberFormatException si el texto no es un entero
            int numero = Integer.parseInt(texto); 
            System.out.println("Conversion exitosa. El numero es: " + numero);
        } catch (NumberFormatException e) {
            System.err.println("¡ERROR!: La cadena '" + texto + "' no tiene el formato de un numero entero valido.");
        }
    }
}