/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {
    private List<Producto> productos;
    private String estado; // Por ejemplo, devuelve: "Pendiente", "Procesando" o "Enviado"
    private Notificable cliente; // Para notificar cambios de estado

    public Pedido(Notificable cliente) {
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
        this.cliente = cliente;
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }

    // Implementación del contrato de la interfaz Pagable
    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal(); // Usamos el método de la interfaz en el Producto
        }
        return total;
    }

    // Método para cambiar estado y notificar
    public void setEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        String mensaje = "El estado de su pedido ha cambiado a: " + nuevoEstado;
        // Notificamos al cliente, gracias a la interfaz Notificable
        cliente.notificar(mensaje); 
    }

    public String getEstado() {
        return estado;
    }
}