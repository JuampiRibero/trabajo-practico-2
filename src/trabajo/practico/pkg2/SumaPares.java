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
public class SumaPares {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sumaPares = 0;
        int num;

        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            num = Integer.parseInt(input.nextLine());

            if (num % 2 == 0 && num != 0) {
                sumaPares += num;
            }
        } while (num != 0);

        System.out.println("La suma de los números pares es: " + sumaPares);
    }
}