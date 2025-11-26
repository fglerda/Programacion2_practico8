/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

public interface PagoConDescuento extends Pago {
    /**
     * Aplica un descuento al monto total.
     * @param monto El monto original al que se aplicará el descuento.
     * @return El monto final después del descuento.
     */
    double aplicarDescuento(double monto);
}