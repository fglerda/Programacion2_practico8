/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package principal;

import ecommerce.*; // Importa todas las clases e interfaces de E-commerce
import excepciones.*; // Importa las clases de excepciones
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException; // Aseguramos la importación si no está en ManejoExcepciones.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ==========================================================
        // PARTE 1: PRUEBA DE INTERFACES (Pagable y Notificable)
        // ==========================================================
        System.out.println("==================================================");
        System.out.println("PARTE 1: PRUEBA DE INTERFACES (E-commerce)");
        System.out.println("==================================================");

        // 1. Crear Productos (implementan Pagable)
        Producto laptop = new Producto("Laptop", 1200.00);
        Producto mouse = new Producto("Mouse Gaming", 35.50);
        
        // 2. Crear Cliente (implementa Notificable)
        Cliente cliente = new Cliente("Ana Torres", "ana.t@gmail.com");

        // 3. Crear Pedido (implementa Pagable y usa Notificable)
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(laptop);
        pedido.agregarProducto(mouse);

        // Usamos el método de la interfaz Pagable para calcular el total
        double montoTotal = pedido.calcularTotal();
        System.out.println("Pedido creado con exito para: " + cliente.getNombre());
        System.out.println("Productos: " + laptop.getNombre() + " y " + mouse.getNombre());
        System.out.println("Total del pedido (Usando Pagable): $" + montoTotal);

        // 4. Probar la notificación
        System.out.println("\n--- Prueba de Notificacion ---");
        pedido.setEstado("Procesando Pago"); // Esto llama a cliente.notificar()
        
        System.out.println("\n--------------------------------------------------");


        // ==========================================================
        // PARTE 1 EXTENDIDA: PRUEBA DE PAGO Y DESCUENTOS (Interfaces Pago)
        // ==========================================================
        System.out.println("\n==================================================");
        System.out.println("PARTE 1 EXTENDIDA: PRUEBA DE PAGO Y DESCUENTOS");
        System.out.println("==================================================");

        // --- 1. Pago con Descuento (TarjetaCredito implementa PagoConDescuento) ---
        System.out.println("\n--- Pago con Tarjeta de Credito (con Descuento) ---");
        PagoConDescuento tarjeta = new TarjetaCredito("1234567890123456");
        tarjeta.procesarPago(montoTotal); 
        
        
        // --- 2. Pago sin Descuento (PayPal implementa solo Pago) ---
        System.out.println("\n--- Pago con PayPal (sin Descuento) ---");
        Pago paypal = new PayPal("contacto@gmail.com");
        paypal.procesarPago(montoTotal); 
        
        System.out.println("\n--------------------------------------------------");


        // ==========================================================
        // PARTE 2: PRUEBA DE EXCEPCIONES
        // ==========================================================
        System.out.println("\n==================================================");
        System.out.println("PARTE 2: PRUEBA DE EXCEPCIONES");
        System.out.println("==================================================");

        // 1. División Segura (ArithmeticException y InputMismatchException)
        // **IMPORTANTE:** Aquí deberías simular una entrada para probar (ej: 7, Enter, 0, Enter)
        // Si no se pide entrada en la consola, se omitirá esta parte.
        // Si no estás solicitando input, puedes usar valores fijos para probar:
        // ManejoExcepciones.dividir(7, 0); // Si tuvieras un método estático que no use Scanner
        ManejoExcepciones.divisionSegura(scanner);

        // 2. Conversión de Cadena (NumberFormatException)
        // **IMPORTANTE:** Aquí deberías simular una entrada (ej: "texto", Enter)
        ManejoExcepciones.conversionSegura(scanner);

        // 4. Excepción Personalizada (EdadInvalidaException)
        TestExcepcionPersonalizada.main(null);


        // 3. y 5. Lectura de Archivo (try-with-resources, IOException, FileNotFoundException)
        System.out.println("\n--- 3. y 5. Lectura de Archivo con try-with-resources ---");
        
        // 1. PRUEBA DE ERROR (Archivo inexistente)
        leerArchivoConTryResources("archivo_inexistente.txt"); 
        
        // 2. PRUEBA DE ÉXITO (Archivo existente)
        leerArchivoConTryResources("test_file.txt");
        
        scanner.close();
    }
    
    /**
     * Implementa la lectura de archivo usando la buena práctica de try-with-resources.
     * Esto garantiza que el BufferedReader se cierre automáticamente, manejando IOException.
     */
    private static void leerArchivoConTryResources(String nombreArchivo) {
        System.out.println("Intentando leer archivo: " + nombreArchivo);
        
        // try-with-resources: Declara recursos AutoCloseable que serán cerrados automáticamente
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) { 
            
            String linea;
            System.out.println("Contenido de " + nombreArchivo + ":");
            while ((linea = br.readLine()) != null) {
                System.out.println("  > " + linea);
            }
            
        // Captura FileNotFoundException (subclase de IOException) y otras IOExceptions.
        } catch (IOException e) { 
            // Mensaje de error modificado para ser más conciso y mostrar el error de IO.
            System.err.println("¡ERROR de IO! " + e.getMessage());
        }
    }
}