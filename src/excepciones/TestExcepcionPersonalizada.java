/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package excepciones;

public class TestExcepcionPersonalizada {

    public static void verificarEdad(int edad) throws EdadInvalidaException {
        // La validación de la regla de negocio
        if (edad < 0 || edad > 120) {
            // Lanzamos nuestra excepción personalizada
            throw new EdadInvalidaException("La edad ingresada (" + edad + ") esta fuera del rango valido (0 a 120).");
        }
        System.out.println("Edad valida: " + edad);
    }

    public static void main(String[] args) {
        System.out.println("\n--- 4. Excepción Personalizada ---");
        
        // Caso 1: Edad válida
        try {
            verificarEdad(45);
        } catch (EdadInvalidaException e) {
            System.err.println("Captura de Error: " + e.getMessage());
        }

        // Caso 2: Edad inválida (lanzamiento y captura)
        try {
            verificarEdad(150); // Lanza la excepción
        } catch (EdadInvalidaException e) {
            // Capturamos el error
            System.err.println("Captura de Error: " + e.getMessage()); 
        }
    }
}