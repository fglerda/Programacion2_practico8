/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package ecommerce;

public interface Notificable {
    /**
     * Recibe y procesa una notificación.
     * @param mensaje El contenido de la notificación.
     */
    void notificar(String mensaje);
}