/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

public class PayPal implements Pago {
    private String emailUsuario;

    public PayPal(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago con PayPal (Usuario: " + emailUsuario + ")");
        System.out.println("Monto: $" + monto);
        System.out.println("Conexion con la pasarela de PayPal exitosa. Pago procesado.");
    }
}