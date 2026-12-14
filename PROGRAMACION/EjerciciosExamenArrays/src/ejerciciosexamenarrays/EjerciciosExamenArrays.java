/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosexamenarrays;

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author r.abad
 */
public class EjerciciosExamenArrays {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
        /*
        1. Realitza un programa que emmagatzema la temperatura al migdia de cada dia de la
setmana i després informa de la mitjana de temperatura setmanal, així com la
temperatura més baixa i més alta. Pots utilitzar el següent array:

        */
//        int[] temp = {20, 25, 21, 16, 17, 19, 21, 23, 24, 22, 25, 15, 21, 23};
//        
//        double max = temp[0];
//        double min = temp[0];
//        
//        
//        System.out.println("La temperatura media de cada día de la semana es: ");
//        double suma = 0;
//        for (int i = 0; i < temp.length; i++) {
//            System.out.print(temp[i]+ " ");
//            
//             if (temp[i] > max) {
//                max = temp[i];
//            }
//            if (temp[i] < min) {
//                min = temp[i];
//            }
//        }
//        
//        System.out.println();
//        
//        double mitjana = suma / temp.length;
//        System.out.println("La media de la temperatura semanal es: "+mitjana);
//        System.out.println("emperatura máxima: " + max);
//        System.out.println("Temperatura mínima: " + min);
//      
        
/*
2. Suposat un array amb 10 notes de 0 a 10 que s'inicialitza amb números aleatoris,
calcula la mitjana de nota dels que han aprovat, i la mitjana de nota dels que han
suspès i indica la quantitat d'aprovats i suspesos.
*/
//Random r = new Random();
//
//int aprobados = 0;
//int suspensos = 0;
//int sumaNotasAprobados = 0;
//int sumaNotasSuspensos = 0;
//int [] notas = new int[10];
//        for (int i = 0; i < notas.length; i++) {
//            notas[i]= r.nextInt(0, 11);
//            if (notas[i]>=5) {
//                aprobados++;
//                sumaNotasAprobados+=notas[i];
//            }else{
//                suspensos++;
//                sumaNotasSuspensos+=notas[i];
//            }
//        }
//        double mediaNotaAprobados = sumaNotasAprobados/notas.length;
//        double mediaNotasSuspensos = sumaNotasSuspensos/notas.length;
//        System.out.println("La media de nota de los que han aprobado es: "+mediaNotaAprobados);
//        System.out.println("La media de nota de los que han suspendido es: "+mediaNotasSuspensos);
//        System.out.println("La cantidad de aprobados es: "+aprobados);
//        System.out.println("La cantidad de suspensos es: "+suspensos);

/*
3. Un alumne té les notes següents aconseguides en una sèrie de proves : 5, 6, 8, 7. El pes
de cada prova en la nota final és 0.3 , 0.2 , 0.2 i 0.3 respectivament. Crea dos arrays
diferents amb aquests valors i calcula la nota final.
*/
//double[] pruebas = {5, 6, 8, 7};
//double [] peso = {0.3, 0.2, 0.2, 0.3};
//double notaFinal = 0;
//        for (int i = 0; i < pruebas.length; i++) {
//            notaFinal = notaFinal+(pruebas[i]*peso[i]);
//            
//            
//   
//        }
//        System.out.println("La nota final es: "+notaFinal);

/*
Donat el següent array de marques de cotxes, mostra aquells que comencen per T.
String[] cotxes = {"Toyota", "Mercedes-Benz", "Ford", "BMW", "Honda", "Tesla", "Volkswagen"};
*/
//String[] cotxes = {"Toyota", "Mercedes-Benz", "Ford", "BMW", "Honda", "Tesla", "Volkswagen"};
//;
//
//        for (int i = 0; i < cotxes.length; i++) {
//            char compara = cotxes[i].charAt(0);
//            if (compara=='t' || compara=='T') {
//                System.out.println(cotxes[i]);
//            }
//           
//        }

/*
Donat el array següent, demana un símbol a l’usuari i mostra si es troba o no a l’array.
char[] simbols = {'?', '?', '*', '-', '*', '?', '*', '+', '+'};
*/
char[] simbols = {'?', '?', '*', '-', '*', '?', '*', '+', '+'};
Scanner s = new Scanner(System.in);
//boolean contador = false;
//int contador2 = 0;
//        System.out.print("Introduce un simbolo: ");
//char usuario = s.next().toLowerCase().charAt(0);
//        for (int i = 0; i < simbols.length; i++) {
//            if (usuario==simbols[i]) {
//                contador=true;
//                contador2++;
//            }
//           
//        }
//        if (contador) {
//            System.out.println("Tu simbolo se encuentra en el array un total de: "+contador2 + " veces");
//        }else{
//            System.out.println("Tu simbolo no se encuentra en el array.");
//        }
        

/*
Dificultat extra: Desplaça automàticament els elements d’un array cap a la dreta
(l'últim passa a ser el primer, el primer passa a ser el segon, etc. ). Per exemple: l’array
{1,2,3,4,5} hauria d’acabar el programa com {5,1,2,3,4}.
*/
//int [] numeros = {1, 2, 3, 4, 5};
//        System.out.println("Array original: ");
//        for (int i = 0; i < numeros.length; i++) {
//            System.out.print(numeros[i]+" ");
//        }
//        System.out.println("Array cambiado: ");
//        // 1. Guardamos el último elemento antes de sobrescribirlo
//int ultim = numeros[numeros.length - 1];
//
//// 2. Desplazamos los elementos hacia la derecha yendo hacia atrás
//for (int i = numeros.length - 1; i > 0; i--) {
//    numeros[i] = numeros[i - 1];
//}
//
//// 3. Ponemos el antiguo último elemento en la primera posición
//numeros[0] = ultim;
//
//// 4. Mostramos el array resultado
//for (int i = 0; i < numeros.length; i++) {
//    System.out.print(numeros[i] + " ");
//}

/*
Dificultat extra: Donat un número enter de 6 dígits, separa’l a un array i fes un
programa que comprova si el número és capicua.
*/
//int num = 0;
//        int[] arr = new int[6];
//        boolean iguals = false;
//        System.out.println("Introdueix un numero de 6 digits:");
//        num = s.nextInt();
//        s.nextLine();
//        arr[0] = num / 100000;
//        arr[1] = (num % 100000) / 10000;
//        arr[2] = (num % 10000) / 1000;
//        arr[3] = (num % 1000) / 100;
//        arr[4] = (num % 100) / 10;
//        arr[5] = num % 10;
//        int j = arr.length-1;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] != arr[j]) {
//                iguals = true;
//            }
//            j--;
//        }
//        if (iguals == true) {
//            System.out.println("No es capicua");
//        } else {
//            System.out.println("Es capicua");
//        }

/*
Donat un array bidimensional d’enters de 3x3, mostra el valor més alt i en quina fila i
columna es troba.
*/
//int[][] arr = {{2, 4, 6},
//                           {3, 8, 10},
//                           {12, 14, 18}};
//int maxim = arr[0][0], filaMaxim = 0, columnaMaxim = 0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                if (maxim < arr[i][j]) {
//                    maxim = arr[i][j];
//                    filaMaxim = i;
//                    columnaMaxim = j;
//                }
//            }
//        }
//                System.out.println("El valor maxim es "+maxim+" situat a \nFila: "+filaMaxim +" Columna: "+columnaMaxim);

             
/*
Donat l’array del mapa inicial del joc de la pràctica PR2, compta i mostra per pantalla la
quantitat de parets (X) que hi ha, de caselles per les quals es pot passar (-) i el número
total de caselles del mapa.
*/
 char[][] mapa = {{'-', '-', '-', '-', '-'},
                        {'-', '-', '-', 'X', 'X'},
                        {'-', 'X', '-', '-', '-'},
                        {'X', '-', '-', '-', '-'},
                        {'-', '-', 'X', 'X', '-'}};
 
 int contadorX = 0;
 int contadorCase = 0;
 int contador;
 
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                if (mapa[i][j]=='-') {
                    contadorCase++;
                }else{
                    contadorX++;
                }
            }
            
        }
       contador = contadorCase+contadorX;
        System.out.println("El total de X es de: "+contadorX);
        System.out.println("El total de casillas por donde se puede pasar es de: "+contadorCase);
        System.out.println("El total de casillas del mapa es: "+contador);
 
 
       
   }
    
}
