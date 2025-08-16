/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repasoparciale;

import java.util.Scanner;

/**
 *
 * @author alber
 */
public class calificaciones {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int notas0_40 = 0, notas41_70 = 0, notas71_100 = 0;
        double suma0_40 = 0, suma41_70 = 0, suma71_100 = 0, sumaTotal = 0;
        int totalNotas = 15;

        for (int i = 1; i <= totalNotas; i++) {
            System.out.print("Ingrese la calificación #" + i + ": ");
            double nota = entrada.nextDouble();

            
            if (nota < 0 || nota > 100) {
                System.out.println("Nota inválida, debe estar entre 0 y 100.");
                i--; 
                continue;
            }

           
            if (nota >= 0 && nota <= 40) {
                notas0_40++;
                suma0_40 += nota;
            } else if (nota >= 41 && nota <= 70) {
                notas41_70++;
                suma41_70 += nota;
            } else if (nota >= 71 && nota <= 100) {
                notas71_100++;
                suma71_100 += nota;
            }

            sumaTotal += nota; 

       
        System.out.println("\nResultados:");
        System.out.println("a. Notas entre 0 y 40: " + notas0_40);
        System.out.println("b. Notas entre 41 y 70: " + notas41_70);
        System.out.println("c. Notas entre 71 y 100: " + notas71_100);
        System.out.println("d. Suma de notas entre 0 y 40: " + suma0_40);
        System.out.println("e. Suma de notas entre 41 y 70: " + suma41_70);
        System.out.println("f. Suma de notas entre 71 y 100: " + suma71_100);
        System.out.println("g. Total de notas ingresadas: " + totalNotas);
        System.out.println("h. Suma de todas las notas: " + sumaTotal);

      
        if (notas71_100 > 0) {
            double promedio71_100 = suma71_100 / notas71_100;
            System.out.println("i. Promedio de notas entre 71 y 100: " + promedio71_100);
        } else {
            System.out.println("i. Promedio de notas entre 71 y 100: No hay notas en este rango.");
        }

        double promedioTotal = sumaTotal / totalNotas;
        System.out.println("j. Promedio de todas las notas: " + promedioTotal);
        
        
    }
}
