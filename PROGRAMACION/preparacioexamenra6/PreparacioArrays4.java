/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PreparacioExamenRA6;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Laura Domínguez
 */
public class PreparacioArrays4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] cotxes = {"Toyota", "Mercedes-Benz", "Ford", "BMW", "Honda", "Tesla", "Volkswagen"};
        for (int i = 0; i < cotxes.length; i++) {
            System.out.print(cotxes[i] +" ");
            
        }
        System.out.println("");
        System.out.println("Cotxes que comencen per T: ");
        for (int i = 0; i < cotxes.length; i++) {
            if (cotxes[i].charAt(0) == 'T') {
                System.out.println(cotxes[i] + " ");
            }
        }
       
    }

}
