/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funciones;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author r.abad
 */
public class Funciones {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void mostrarArray(int[] arrays) {
        for (int i = 0; i < arrays.length; i++) {
            System.out.print(arrays[i] + " ");
        }
        System.out.println();

    }

    public static void mostrarParoImpar(int num1) {
        if (num1 % 2 == 0) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }
    }

    public static void mostrarCirculo(double radio) {

        double area = Math.PI * Math.pow(radio, 2);
        System.out.println("El area del circulo es: " + area);
    }

    public static void mostrarTriangulo(double base, double altura) {
        double area = (base * altura) / 2;
        System.out.println("El area del triangulo es: " + area);
    }

    public static void mostrarCuadrado(double costado1, double costado2) {
        double area = costado1 * costado2;
        System.out.println("El area del cuadrado es: " + area);
    }
    
    

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        // Funcions0
        /*
• Void1: Fes un mètode per simplificar el codi de l'exercici 0, és a dir, fes una
funció sense retorn que rebi l’array per paràmetre i el mostri.
         */
//        int [] numeros = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        ////        mostrarArray(numeros);
//                
//        
//         numeros[4]=13;
////        mostrarArray(numeros);
//        
//         
//         
//         numeros[5]=numeros[3]+numeros[4];
////         mostrarArray(numeros);
//         
//         
//         
//         System.out.println("Dime una posición (del 0 al 9)");
//         int usuarioPosicion = s.nextInt();
//         s.nextLine();
//         
//         numeros[usuarioPosicion]=numeros[2];
//         mostrarArray(numeros);

/*
Void2: Crea un programa que demani un número a l’usuari al main. Després,
crea una funció sense retorn on li passem per paràmetre aquest número perquè
ens indiqui si és o no un nombre parell, ha de mostrar el resultat per pantalla.
*/
//System.out.print("Introduce un número: ");
//int numUsuario = s.nextInt();
//s.nextLine();
//mostrarParoImpar(numUsuario);

/*
● Void3: Crea tres mètodes void que calculi i mostri l’àrea d’un cercle, quadrat o
triangle (una funció per cada figura). Al Main, demanarem quina figura volem
calcular i segons el tipus, ens demanarà les dades que siguin necessàries. Crea
tres mètodes void (un per cada figura)
*/
//mostrarCirculo(2);
//        mostrarTriangulo(2, 3);
//        mostrarCuadrado(3, 3);

/*
voidExtra: Dissenya una funció amb les següents característiques i prova-la des del
main.
/**
* Funció: trobarArray
* Serveix per buscar un número en un array i indicar si es troba a l’array
* També ha de dir si el número és parell o senar.
* @param arrayNumeros int[]
* @param numero int
*/



    }

}
