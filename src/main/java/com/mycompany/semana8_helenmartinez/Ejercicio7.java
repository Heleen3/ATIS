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
import java.util.Random;

public class Ejercicio7 {
    Scanner entrada = new Scanner(System.in);
    public void adivinarNumero(){
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("       ADIVINAR NUMERO DEL 1 AL 100         ");
            System.out.println("-------------------------");
            System.out.println("1. Adivinar número");
            System.out.println("2. Salir");
            System.out.print("Ingresa una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    Random r = new Random();
                    int numero = r.nextInt(100) + 1;
                    int intento;
                    int intentosHechos = 0;
                    
                    do{
                        System.out.println("Adivina el número entre el 1 y el 100");
                        intento = entrada.nextInt();
                        intentosHechos++;
                        
                        if (intento < numero ) {
                            System.out.println("Demasiado bajo");
                        }else if(intento > numero){
                            System.out.println("Demasiado alto");
                        }else{
                            System.out.println("¡Felicidades, lo adivinaste!" );
                            System.out.println("Lo lograste en " +  intentosHechos + " intentos");
                        }
                    } while(intento != numero);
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
