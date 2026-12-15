/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funciones;

import java.io.PrintStream;

/**
 *
 * @author r.abad
 */
public class FuncionesEjercicioExtra {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void trobarArray(int[] array, int numero) {
        boolean encuentra = false;

        for (int i = 0; i < array.length; i++) {
            if (numero == array[i]) {
                encuentra = true;
            }

        }
        if (encuentra) {
            System.out.println("El número se encuentra en el array.");
            if (numero % 2 == 0) {
                System.out.println("El número es par. ");
            } else {
                System.out.println("El número es impar.");
            }
        } else {
            System.out.println("El número no se encuentra en el array.");
        }

    }

    public static void main(String[] args) {
        int[] numeros = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        trobarArray(numeros, 12);

    }

}
