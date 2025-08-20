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
public class DivisionYCasteo {
    
    public static void main(String[] args) {
    // a. Escribe un programa que divida dos números enteros ingresados por el usuario.
    // b. Modifica el código para usar double en lugar de int y compara los resultados.
    
    Scanner input = new Scanner(System.in);
      int primerNum, segundoNum;
      double total;
      
    System.out.print("Ingresa el primer número: ");
    primerNum = Integer.parseInt(input.nextLine());
    
    System.out.print("Ingresa el segundo número: ");
    segundoNum = Integer.parseInt(input.nextLine());
    
    total = ((double) primerNum / segundoNum);
    
        System.out.println("El resultado es " + total);
        
    
}
}