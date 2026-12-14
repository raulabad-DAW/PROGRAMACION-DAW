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
public class PreparacioArrays1SenseSort {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] temp = {20, 25, 21, 16, 17, 19, 21, 23, 24, 22, 25, 15, 21, 23};
        int  suma = 0, cont = 0, min = temp[0], max = temp[0];
        double mitjana = 0;
        for (int i = 0; i < temp.length; i++) {
            suma = suma + temp[i];
            if (min > temp[i]) {
                min = temp[i];
            }
            if (max < temp[i]) {
                max = temp[i];
            }
        }
        mitjana = (double) suma / (double) temp.length;
        System.out.println("La mitjana de la temp es: " + mitjana);
        System.out.println("La temperatura minima es: " + min);
        System.out.println("La temperatura maxima es: " + max);
    }

}
