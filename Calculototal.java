/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculototal;
import java.util.Scanner;

/**
 *
 * @author z1994
 */
public class Calculototal {

    public static double calcularpromedio (double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }
    public static void main(String[]args) {
        Scanner teclado = new Scanner(System.in);
        double n1, n2, resultado;
        System.out.println("Ingrese la primera nota:");
        n1 = teclado.nextDouble();
        
        System.out.println("Ingrese la segunda nota:");
        n2 = teclado.nextDouble();
        
        resultado = calcularpromedio(n1, n2);
        
        System.out.println("El promedio es: " + resultado);
        
    }
}
