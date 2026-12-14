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
public class PreparacioArrays8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] arr = {{1, 1, 1}, {2, 2, 5}, {3, 3, 3}};
        int maxim = arr[0][0], filaMaxim = 0, columnaMaxim = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (maxim < arr[i][j]) {
                    maxim = arr[i][j];
                    filaMaxim = i;
                    columnaMaxim = j;
                }
            }
        }
        System.out.println("El valor maxim es "+maxim+" situat a \nFila: "+filaMaxim +" Columna: "+columnaMaxim);
    }

}
