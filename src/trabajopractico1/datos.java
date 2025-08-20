/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopractico1;

import java.util.Scanner;

/**
 *
 * @author macac
 */
public class datos {
    public static void main(String[] args) {
        
        /* Escribe un programa que solicite al usuario ingresar su nombre y edad, y luego
           los muestre en pantalla. Usa Scanner para capturar los datos*/
        Scanner input = new Scanner(System.in);
        String nombre;
        int edad;
        
        System.out.println("Ingresa tu nombre: ");
        nombre = input.nextLine();
        
        System.out.println("Ingresa tu edad: ");
        edad = input.nextInt();
        
        System.out.println(nombre);
        System.out.println(edad);
}
}