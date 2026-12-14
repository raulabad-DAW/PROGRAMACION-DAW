/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PreparacioExamenRA6;

/**
 *
 * @author Laura
 */
public class PreparacioArrays3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] notes = {5, 6, 8, 7};
        double[] ponderacio = {0.3, 0.2, 0.3, 0.2};
        double mitjana = 0;
        for (int i = 0; i < notes.length; i++) { //podem escollir la longitud de qualsevol dels dos arrays.
            mitjana = mitjana + (notes[i] * ponderacio[i]);
        }
        System.out.println(mitjana);
    }
}


