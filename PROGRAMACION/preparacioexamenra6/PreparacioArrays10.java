/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PreparacioExamenRA6;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author Laura Domínguez
 */
public class PreparacioArrays10 {

    /**
     * @param args the command line arguments
     */
    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        char[][] caracters = {
            {'a', 'B', '3', 'x'},
            {'d', 'E', '7', 'a'},
            {'Z', '1', 'u', 'm'}
        };
        Scanner s = new Scanner(System.in);
        int comptador = 0;
        System.out.print("Introdueix un caràcter: ");
        char caracter = s.next().charAt(0);
        for (int i = 0; i < caracters.length; i++) {
            for (int j = 0; j < caracters[i].length; j++) {
                if (caracters[i][j] == caracter) {
                    comptador++;
                }
            }
        }
        if (comptador > 0) {
            System.out.println("El caràcter apareix " + (comptador > 1 ? comptador + " vegades." : " 1 vegada."));
        }else{
            System.out.println("El caràcter no apareix a l'array.");
        }

    }

}
