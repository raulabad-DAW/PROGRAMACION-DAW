/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosexamenarrays;

import java.io.PrintStream;
import java.util.Random;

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

   }
    
}
