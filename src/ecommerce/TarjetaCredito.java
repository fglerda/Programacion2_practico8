/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

public class TarjetaCredito implements PagoConDescuento {
    private String numeroTarjeta;
    private double tasaDescuento = 0.10; // 10% de descuento

    public TarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago(double monto) {
        double montoFinal = aplicarDescuento(monto);
        System.out.println("Pago con Tarjeta de Credito ****" + numeroTarjeta.substring(numeroTarjeta.length() - 4));
        System.out.println("Monto original: $" + monto + ", Monto Final c/ Descuento: $" + montoFinal);
        System.out.println("Pago procesado con exito.");
    }

    @Override
    public double aplicarDescuento(double monto) {
        System.out.println("Aplicando descuento del 10% por Tarjeta.");
        return monto * (1 - tasaDescuento);
    }
}