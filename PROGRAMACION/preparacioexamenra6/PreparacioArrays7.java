/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PreparacioExamenRA6;

import java.util.Scanner;

/**
 *
 * @author Laura
 */
public class PreparacioArrays7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int[] arr = new int[6];
        boolean iguals = false;
        System.out.println("Introdueix un numero de 6 digits:");
        num = sc.nextInt();
        sc.nextLine();
        arr[0] = num / 100000;
        arr[1] = (num % 100000) / 10000;
        arr[2] = (num % 10000) / 1000;
        arr[3] = (num % 1000) / 100;
        arr[4] = (num % 100) / 10;
        arr[5] = num % 10;
        int j = arr.length-1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                iguals = true;
            }
            j--;
        }
        if (iguals == true) {
            System.out.println("No es capicua");
        } else {
            System.out.println("Es capicua");
        }

    }

}
