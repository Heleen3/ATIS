/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana8_helenmartinez;

import java.util.Scanner;

/**
 *
 * @author MINEDUCYT
 */
public class Semana8_HelenMartinez {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    
    double saldo = 500.00;
    int opcion;
    
    do {
        System.out.println("-------------------------");
        System.out.println("    CAJERO AUTOMATICO     ");
        System.out.println("-------------------------");
        System.out.println("Por favor seleccione una opción:");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
    
    opcion = entrada.nextInt(); 
    switch(opcion){
        case 1:
            System.out.print("Saldo actual: " + saldo);
        break;
    
        case 2:
            System.out.print("Ingrese la cantidad a depositar: $");
            double deposito = entrada.nextDouble();
            if(deposito > 0){
                saldo+= deposito;
                System.out.println("\n Deposito exitoso. Nuevo actual: " + saldo);
            }else{
                System.out.println("Cantidad invalida");
            }
        break;
    
        case 3:
            System.out.print("Ingrese la cantidad a retirar: $");
            double retiro = entrada.nextDouble();
            if(retiro > 0 && retiro <= saldo){
                saldo -= retiro;
                System.out.println("\n Retiro exitoso. Nuevo saldo: " + saldo);
            }else{
                System.out.println("Cantidad invalida o fondos insuficiente");
            }
        break;
        
        case 4:
            System.out.println("Graciar por usar nuestros servicios");
        break;
    default:
        System.out.println("Opcion invalida. Intente de nuevo");
    }
    System.out.println("");
    }while (opcion != 4);
    
    Ejercicio2 ejercicio2 = new Ejercicio2();
    ejercicio2.calculadora();
    
    Ejercicio3 ejercicio3 = new Ejercicio3();
    ejercicio3.numerosPrimos();
    
    Ejercicio4 ejercicio4 = new Ejercicio4();
    ejercicio4.fibonacci();
    
    Ejercicio5 ejercicio5 = new Ejercicio5();
    ejercicio5.factorial();
    
    Ejercicio6 ejercicio6 = new Ejercicio6();
    ejercicio6.calificaciones();
    
    Ejercicio7 ejercicio7 = new Ejercicio7();
    ejercicio7.adivinarNumero();
    
    Ejercicio8 ejercicio8 = new Ejercicio8();
    ejercicio8.inventario();
   }
    
}
