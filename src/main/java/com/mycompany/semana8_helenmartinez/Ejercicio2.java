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

public class Ejercicio2 {
    Scanner entrada = new Scanner(System.in);

    public void calculadora() {
        double num1, num2;
        int opcion;

        do {
            System.out.println("-------------------------");
            System.out.println("    CALCULADORA     ");
            System.out.println("-------------------------");
            System.out.println("Por favor escoge una opción :)");
            System.out.println("1. Suma ");
            System.out.println("2. Resta ");
            System.out.println("3. Multiplicación ");
            System.out.println("4. División ");
            System.out.println("5. Potencia ");
            System.out.println("6. Raíz ");
            System.out.println("7. Salir");

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el primer valor: ");
                    num1 = entrada.nextDouble();
                    System.out.println("Ingresa el segundo valor: ");
                    num2 = entrada.nextDouble();
                    double suma = num1 + num2;
                    System.out.println("El resultado de la suma es: " + suma);
                    break;
                    
                case 2:
                    System.out.println("Ingresa el primer valor: ");
                    num1 = entrada.nextDouble();
                    System.out.println("Ingresa el segundo valor: ");
                    num2 = entrada.nextDouble();
                    double resta = num1 - num2;
                    System.out.println("El resultado de la resta es: " + resta);
                break;
                
                case 3:
                    System.out.println("Ingresa el primer valor: ");
                    num1 = entrada.nextDouble();
                    System.out.println("Ingresa el segundo valor: ");
                    num2 = entrada.nextDouble();
                    double multiplicacion = num1 * num2;
                    System.out.println("El resultado de la multiplicación es: " + multiplicacion);
                 break;
                 
                case 4:
                    System.out.println("Ingresa el primer valor: ");
                    num1 = entrada.nextDouble();
                    System.out.println("Ingresa el segundo valor: ");
                    num2 = entrada.nextDouble();
                    if(num2 != 0 ){
                        double division = num1 / num2;
                        System.out.println("El resultado de la división es: " + division);
                    }else{
                        System.out.println("Por favor digita un numero diferente de 0.");
                    }
                break;
                
                case 5:
                    System.out.print("Ingresa la base: ");
                    num1 = entrada.nextDouble();
                    System.out.print("Ingresa la potencia: ");
                    num2 = entrada.nextDouble();
                    double potencia = Math.pow(num1, num2);
                    System.out.println("El resultado de la potencia es: " + potencia);
                break;
                
                case 6:
                    System.out.println("Ingresa el número que deseas sacarle raiz");
                    num1 = entrada.nextDouble();
                    double raiz = Math.sqrt(num1);
                    System.out.println("El resultado de la raiz es: " + raiz);
                break;
                case 7:
                    System.out.println("Saliendo de la calculadora");
                break;
                default:
                    System.out.println("Intente de nuevo.");
            }
        } while (opcion != 7);
    }
}

