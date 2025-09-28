/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana8_helenmartinez;

import java.util.Scanner;

/**
 *
 * @author MINEDUCYT
 */
import java.util.ArrayList;
public class Ejercicio8 {
    Scanner entrada = new Scanner(System.in);
    public void inventario(){
        int opcion;
        
        ArrayList<String> productos = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        ArrayList<Integer> cantidades = new ArrayList<>();
        do {
            System.out.println("-------------------------");
            System.out.println("       SISTEMA DE INVENTARIO         ");
            System.out.println("-------------------------");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular total del inventario");
            System.out.println("4. Salir");
            System.out.print("Ingresa una opción: ");
            opcion = entrada.nextInt();
            
            
            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el nombre del producto: ");
                    entrada.nextLine();
                    String nombre = entrada.nextLine();
                    
                    System.out.println("Ingresa el precio del producto: ");
                    Double precio = entrada.nextDouble();
                    
                    System.out.println("Ingresa la cantidad de los productos: ");
                    int cantidad = entrada.nextInt();
                    
                    productos.add(nombre);
                    precios.add(precio);
                    cantidades.add(cantidad);
                    System.out.println("Producto agregado");
                    break;

                case 2:
                    System.out.println("Productos registrados");
                    for (int i = 0; i < productos.size(); i++) {
                        String nombreProd = productos.get(i);
                        Double precioProd = precios.get(i);
                        int cantidadProd = cantidades.get(i);
                        System.out.println("\nNombre del producto: " + nombreProd + 
                                "\nPrecio del producto: $ " + precioProd + 
                                "\nCantidad de productos: " + cantidadProd);
                    }
                    break;
                    
                case 3:
                    double totalInventario = 0;
                    for (int i = 0; i < productos.size(); i++) {
                       totalInventario += precios.get(i) * cantidades.get(i);
                    }
                    System.out.println("El total del inventario es: $" + totalInventario);
                break;
                
                case 4: 
                    System.out.println("Gracias por utilizar el sistema de inventario");
                break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 4);
    }
}
