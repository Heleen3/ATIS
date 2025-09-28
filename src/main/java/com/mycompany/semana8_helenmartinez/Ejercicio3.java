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
public class Ejercicio3 {
    Scanner entrada = new Scanner(System.in);
    public void numerosPrimos(){
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("     NUMEROS PRIMOS      ");
            System.out.println("-------------------------");
            System.out.println("1. Determinar si un número es primo");
            System.out.println("2. Salir");
            System.out.print("Opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa un número: ");
                    int numero = entrada.nextInt();
                    boolean primo = true;

                    if (numero < 2) {
                        primo = false;
                    } else {
                        for (int i = 2; i <= numero / 2; i++) {
                            if (numero % i == 0) {
                                primo = false;
                                break; // No sigue buscando divisores
                            }
                        }
                    }

                    if (primo) {
                        System.out.println(numero + " es primo");
                    } else {
                        System.out.println(numero + " no es primo");
                    }
                    break;

                case 2:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 2);
    }
    
}
