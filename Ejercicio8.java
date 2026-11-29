/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estructuras_de_control;

import java.util.Scanner;

/**
 * @author Maybelin Micaela Herrera Niebla
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clave;

        System.out.print("Ingrese la contrasena: ");
        clave = sc.nextLine();

        while (!clave.equals("java2026")) {
            System.out.println("Contrasena incorrecta.");
            System.out.print("Ingrese la contrasena nuevamente: ");
            clave = sc.nextLine();
        }

        System.out.println("Acceso concedido.");
        sc.close();
    }
}

