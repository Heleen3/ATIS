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
public class Ejercicio6 {
    Scanner entrada = new Scanner(System.in);
    public void calificaciones(){
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("       ESTADISTICA DE CALIFICACIONES         ");
            System.out.println("-------------------------");
            System.out.println("1. Calcular promedio de notas");
            System.out.println("2. Salir");
            System.out.print("Ingresa una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la cantidad de notas: ");
                    int cantidad = entrada.nextInt();                    
                    double suma = 0;
                    double notaMayor = Double.MIN_VALUE;
                    double notaMenor = Double.MAX_VALUE;
                    for (int i = 1; i <= cantidad; i++) {
                        System.out.print("Ingresa la nota: " + i + ": ");
                        double notas = entrada.nextDouble();
                        
                        suma += notas;
                        if (notas > notaMayor) {
                            notaMayor = notas;
                        }

                        if (notas < notaMenor) {
                            notaMenor = notas;
                        }
                    }
                    double promedio = suma / cantidad;
                    System.out.println("El promedio general es: " + promedio);
                    System.out.println("La mayor nota es: " + notaMayor);
                    System.out.println("La menor nota es: " + notaMenor);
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
