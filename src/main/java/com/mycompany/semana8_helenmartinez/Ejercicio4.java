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
public class Ejercicio4 {
    Scanner entrada = new Scanner(System.in);
    
    public void fibonacci(){
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("     SERIE FIBONACCI     ");
            System.out.println("-------------------------");
            System.out.println("1. Imprimir Fibonacci");
            System.out.println("2. Salir");
            System.out.print("Opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la cantidad de valores que desea imprimir: ");
                    int cantidad = entrada.nextInt();

                    int num1 = 0;
                    int num2 = 1;
                    int suma = 1;

                    for (int i = 0; i < cantidad; i++) {
                        System.out.println(num1);  
                        suma = num1 + num2;
                        num1 = num2;
                        num2 = suma;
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
