/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg2;

import java.util.Scanner;
/**
 *
 * @author juamp
 */
public class CalculadoraDescuento {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(input.nextLine());

        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = input.nextLine().toUpperCase();

        double descuento = 0.0;

        if (categoria.equals("A")) {
            descuento = 10.0;
        } else if (categoria.equals("B")) {
            descuento = 15.0;
        } else if (categoria.equals("C")) {
            descuento = 20.0;
        } else {
            System.out.println("Categoría no válida.");
        }

        double precioFinal = precio - (precio * descuento / 100);

        System.out.println("Precio original: " + precio);
        System.out.println("Descuento aplicado: " + descuento + "%");
        System.out.println("Precio final: " + precioFinal);
    }
}