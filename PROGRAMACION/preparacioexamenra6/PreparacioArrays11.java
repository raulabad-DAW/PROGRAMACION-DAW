/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PreparacioExamenRA6;

import java.io.PrintStream;

/**
 *
 * @author Laura Domínguez
 */
public class PreparacioArrays11 {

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
        int comptadorMajuscules = 0, comptadorMinuscules = 0, comptadorDigits = 0;
        for (int i = 0; i < caracters.length; i++) {
            for (int j = 0; j < caracters[i].length; j++) {
                if (Character.isUpperCase(caracters[i][j])) {
                    comptadorMajuscules++;
                }
                if (Character.isLowerCase(caracters[i][j])) {
                    comptadorMinuscules++;
                }
                if (Character.isDigit(caracters[i][j])) {
                    comptadorDigits++;
                }
            }
        }
        System.out.println("Majúscules: " + comptadorMajuscules);
        System.out.println("Minúscules: " + comptadorMinuscules);
        System.out.println("Digits: " + comptadorDigits);

    }

}
