/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

public class Producto implements Pagable {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Implementación del contrato de la interfaz Pagable
    @Override
    public double calcularTotal() {
        return this.precio; // Para un producto, el total es su precio
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Método para representación en String
    @Override
    public String toString() {
        return nombre + " (Precio: $" + precio + ")";
    }
}