/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana8_helenmartinez;

/**
 *
 * @author MINEDUCYT
 */
import java.util.Scanner;
public class Ejercicio5 {
    Scanner entrada = new Scanner(System.in);
        public void factorial(){
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("       NUMERO FACTORIAL         ");
            System.out.println("-------------------------");
            System.out.println("1. Calcular número factorial");
            System.out.println("2. Salir");
            System.out.print("Ingresa una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el número: ");
                    double numero = entrada.nextDouble();
                    double factorial = 1;

                    for (int i = 1; i <= numero; i++) {
                        factorial = i * factorial;
                    }

                    System.out.println("El resultado del factorial es: " + factorial);
                    break;

                case 2:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 2);
    }
    
}
