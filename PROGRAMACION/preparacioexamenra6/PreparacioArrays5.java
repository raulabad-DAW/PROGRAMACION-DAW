/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PreparacioExamenRA6;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Laura Domínguez
 */
public class PreparacioArrays5 {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
        char[] simbols = {'?', '?', '*', '-', '*', '?', '*', '+', '+'};

        for (int i = 0; i < simbols.length; i++) {
            System.out.print(simbols[i] + " ");
        }
        System.out.println("");
        Scanner s = new Scanner(System.in);
        System.out.print("Introdueix un símbol: ");
        char simbol = s.next().charAt(0);
        boolean trobat = false;
        for (int i = 0; i < simbols.length; i++) {
            if (simbol == simbols[i]) {
                trobat = true;
            }
        }
        if (trobat == true) {
            System.out.println("S'ha trobat el símbol");
        } else {
            System.out.println("No s'ha trobat el símbol");
        }
    }

}
