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
public class PreparacioArrays9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        char[][] mapa = {{'-', '-', '-', '-', '-'}, {'-', '-', '-', 'X', 'X'}, {'-', 'X', '-', '-', '-'}, {'X', '-', '-', '-', '-'}, {'-', '-', 'X', 'X', '-'}};
        int contCami = 0, contParets = 0;
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                if (mapa[i][j] == 'X') {
                    contParets++;
                }
                if (mapa[i][j] == '-') {
                    contCami++;
                }
            }
        }
        System.out.println("El numero de camins lliures es " + contCami);
        System.out.println("El numero de parets es " + contParets);
        System.out.println("El numero de caselles es " + mapa.length * mapa[0].length);
    }

}
