/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package ecommerce;

public class Cliente implements Notificable {
    private String nombre;
    private String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    // Implementación del contrato de la interfaz Notificable
    @Override
    public void notificar(String mensaje) {
        System.out.println("--- Notificacion para " + nombre + " ---");
        System.out.println("Email: " + email);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("-------------------------------------");
    }

    public String getNombre() {
        return nombre;
    }
}