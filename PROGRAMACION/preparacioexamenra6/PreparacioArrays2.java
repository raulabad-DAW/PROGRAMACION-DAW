/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PreparacioExamenRA6;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class PreparacioArrays2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double[] notes = new double[10];
        Random r = new Random();
        double sumaSuspesos = 0, sumaAprovats = 0, contSuspesos = 0, contAprovats = 0, mitjanaSuspesos = 0, mitjanaAprovats = 0;
        System.out.print("Llistat de notes: ");
        for (int i = 0; i < notes.length; i++) {
            notes[i]=r.nextDouble(0,10);
            System.out.print(notes[i] + " ");
            if (notes[i] < 5) {
                sumaSuspesos = sumaSuspesos + notes[i];
                contSuspesos++;
            }
            if (notes[i] > 5) {
                sumaAprovats = sumaAprovats + notes[i];
                contAprovats++;
            }
        }
        System.out.println();
        mitjanaSuspesos = sumaSuspesos / contSuspesos;
        mitjanaAprovats = sumaAprovats / contAprovats;
        System.out.println("La mitjana dels suspesos es: " + mitjanaSuspesos);
        System.out.println("La mitjana dels aprovats es: " + mitjanaAprovats);
    }

}
