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
public class importePesosGasolinera {
    

    
    public static double calcularImporte(String clave, double litros) {
        double precioPorLitroDolares = 0;

        switch(clave.toUpperCase()) {
            case "A": 
                precioPorLitroDolares = 7;
                break;
            case "B": 
                precioPorLitroDolares = 7.50;
                break;
            case "C": 
                precioPorLitroDolares = 5;
                break;
            default:
                System.out.println("Clave inválida.");
                return -1; 
        }

        double tipoCambio = 7; 
        return litros * precioPorLitroDolares * tipoCambio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la clave de gasolina (A, B, C): ");
        String clave = sc.nextLine();

        System.out.print("Ingrese los litros consumidos: ");
        double litros = sc.nextDouble();

        double importe = calcularImporte(clave, litros);

        if (importe != -1) {
            System.out.printf("El importe a pagar es: Q%.2f quetzales\n", importe);
        }
     }  

   
    
}
