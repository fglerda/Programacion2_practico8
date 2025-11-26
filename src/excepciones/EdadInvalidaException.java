/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package excepciones;

/**
 * Excepción personalizada para errores de edad fuera de rango.
 */
public class EdadInvalidaException extends Exception {
    // Constructor que recibe un mensaje
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}