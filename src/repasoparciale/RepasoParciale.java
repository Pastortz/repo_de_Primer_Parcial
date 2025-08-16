/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repasoparciale;

import java.util.Scanner;

/**
 *
 * @author alber
 */
public class RepasoParciale {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner Entrada = new Scanner(System.in);

        for (int i = 1; i <= 15; i++) {
            System.out.print("Ingrese el sueldo #" + i + ": ");
            double sueldo = Entrada.nextDouble();

            if (sueldo > 7000) {
                System.out.println("Excelente sueldo");
            } else if (sueldo >= 4000 && sueldo <= 7000) {
                System.out.println("Sueldo Bueno");
            } else if (sueldo < 4000) {
                System.out.println("Necesita un aumento");
            }
            System.out.println("-------------------------------");
        }

        
    }
    
}
