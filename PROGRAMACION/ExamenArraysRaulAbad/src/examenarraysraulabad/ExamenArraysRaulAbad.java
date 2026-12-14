/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenarraysraulabad;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author r.abad
 */
public class ExamenArraysRaulAbad {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
//        EXERCICI 1. MULTIPLICACIO PER 4
        
        int[] numeros = {12, 3, 15, 7, 1, 14, 9, 4, 11, 6, 2, 13, 5, 8, 10};
        int[] numeros2 = new int[15];
    
        for (int i = 0; i < numeros2.length; i++) {
            numeros2[i]=numeros[i]*4;
            System.out.print(numeros2[i]+" ");
        }
        
//        EXERCICI 2
        int [] nums = {1, -2, -6, -6, 7, 1, 2, -3, 7, -9, 15, -18};
        String[] valor = new String[12];
        
        for (int i = 0; i < valor.length; i++) {
            if (nums[i]>0) {
                valor[i]= "Positvo";
            }else{
                valor[i]= "Negativo";
            }
            System.out.print(valor[i]+" ");
        }

//EXERCICI 3 
String [][] countries = {{"Denmark", "Copenhagen", "Europa"}, 
                                   {"France", "Paris", "Europa"}, 
                                   {"Italy", "Rome", "Europa"}, 
                                   {"Germany", "Berlin", "Europa"}, 
                                   {"United Kingdom", "London", "Europa"}};

        System.out.print("Dime el nombre de un pais (en inglés): ");
        String pais = s.nextLine();
        boolean esTroba = false;
        
        for (int i = 0; i < countries.length; i++) {
            for (int j = 0; j < countries[i].length; j++) {
                if (countries[i][j].equalsIgnoreCase(pais)) {
                    esTroba=true;
                    System.out.println(countries[i][j]);
                    
                }
            }
        }
        
            
        
        
        
            
            
//            EXERCICI 4
            char[][] lletres = {{'a', 'b', 'i', 'e'}, {'i', 'a', 'u', 'o'}, {'g', 'h', 'i', 'u'}};
            int vocalA = 0;
            int vocalE = 0;
            int vocali= 0;
            int vocalO = 0;
            int vocalU = 0;
            for (int i = 0; i < lletres.length; i++) {
                for (int j = 0; j < lletres[i].length; j++) {
                    if (lletres[i][j]=='a') {
                        vocalA++;
                    }
                     if (lletres[i][j]=='e'){
                        vocalE++;
                }
                     if (lletres[i][j]=='i'){
                        vocali++;
                }
                     if (lletres[i][j]=='o'){
                        vocalO++;
                }
                     if (lletres[i][j]=='u'){
                        vocalU++;
                }
        }
            }
            System.out.println("El total de a es: "+vocalA);
            System.out.println("El total de e es: "+vocalE);
            System.out.println("El total de i es: "+vocali);
            System.out.println("El total de o es: "+vocalO);
            System.out.println("El total de u es: "+vocalU);
        
            
      


    }
          
    }
    

