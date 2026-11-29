/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estructuras_de_control;

import java.util.Scanner;

/**
 * @author Maybelin Micaela Herrera Niebla
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, cantidad = 0, suma = 0;

        System.out.print("Ingrese un numero (negativo para terminar): ");
        numero = sc.nextInt();

        while (numero >= 0) {
            cantidad++;
            suma += numero;
            System.out.print("Ingrese otro numero (negativo para terminar): ");
            numero = sc.nextInt();
        }

        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
        sc.close();
    }
}

