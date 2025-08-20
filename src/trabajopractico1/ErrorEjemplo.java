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
public class ErrorEjemplo {
    
    public static void main(String[] args) {
        
    /*Corrige el siguiente código para que funcione correctamente. Explica qué error
       tenía y cómo lo solucionaste. */
   
   /* Scanner scanner = new Scanner(System.in);
    System.out.print("Ingresa tu nombre: ");
    String nombre = scanner.nextInt(); // ERROR --> next.Int() se usa para enteros. Acá estamos pidiendo al user que ingrese su nombre (string)
    System.out.println("Hola, " + nombre); */
    
    // Correcto
    
    Scanner scanner = new Scanner(System.in);
    System.out.print("Ingresa tu nombre: ");
    String nombre = scanner.nextLine();
    System.out.println("Hola, " + nombre);
   
    }
    }