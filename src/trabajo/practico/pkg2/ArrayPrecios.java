/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg2;
/**
 *
 * @author juamp
 */
public class ArrayPrecios {

    public static void main(String[] args) {

        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        for (int i = 0; i < precios.length; i++) {
            System.out.println("Producto " + (i+1) + " - Precio: $" + precios[i]);
        }
        
        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        for (int i = 0; i < precios.length; i++) {
            System.out.println("Producto " + (i+1) + " - Precio: $" + precios[i]);
        }
    }
}