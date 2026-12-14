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
public class PreparacioArrays12 {

    /**
     * @param args the command line arguments
     */
    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        char[][] test = {
            {'1', '2', '3', '4', '5', '6', '7', '8', '9'},
            {'a', 'c', 'b', 'd', 'a', 'b', 'c', 'a', 'd'}
        };
        Scanner s = new Scanner(System.in);
        System.out.print("Quina pregunta vols consultar? ");
        char pregunta = s.next().charAt(0);
        for (int i = 0; i < test[0].length; i++) {
            if (test[0][i] == pregunta) {
                System.out.println("La resposta correcte es " + test[1][i]);
            }
        }
    }

}
