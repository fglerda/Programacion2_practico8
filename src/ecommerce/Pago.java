/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

public interface Pago {
    /**
     * Procesa un pago por el monto especificado.
     * @param monto El valor a procesar.
     */
    void procesarPago(double monto);
}