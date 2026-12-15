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
// char[][] mapa = {{'-', '-', '-', '-', '-'},
//                        {'-', '-', '-', 'X', 'X'},
//                        {'-', 'X', '-', '-', '-'},
//                        {'X', '-', '-', '-', '-'},
//                        {'-', '-', 'X', 'X', '-'}};
// 
// int contadorX = 0;
// int contadorCase = 0;
// int contador;
// 
//        for (int i = 0; i < mapa.length; i++) {
//            for (int j = 0; j < mapa[i].length; j++) {
//                if (mapa[i][j]=='-') {
//                    contadorCase++;
//                }else{
//                    contadorX++;
//                }
//            }
//            
//        }
//       contador = contadorCase+contadorX;
//        System.out.println("El total de X es de: "+contadorX);
//        System.out.println("El total de casillas por donde se puede pasar es de: "+contadorCase);
//        System.out.println("El total de casillas del mapa es: "+contador);
 
 /*
10. Donat aquest array de caràcters:
char[][] caracters= {{'a', 'B', '3', 'x'},{'d', 'E', '7', 'a'}, {'Z', '1', 'u',
'm'}};
Demana a l’usuari un caràcter i digues si es troba a l’array. Si apareix, indica quantes
vegades surt.

*/
// char[][] caracters= {{'a', 'B', '3', 'x'},{'d', 'E', '7', 'a'}, {'Z', '1', 'u',
//'m'}};
// int contador = 0;
// boolean esTroba = false;
//        System.out.println("Dime un caracter: ");
//        char usuario = s.next().charAt(0);
//        for (int i = 0; i < caracters.length; i++) {
//            for (int j = 0; j < caracters[i].length; j++) {
//                if (caracters[i][j]==usuario) {
//                    contador++;
//                    esTroba = true;
//                }
//            }
//        }
//        if (esTroba) {
//            System.out.println("Tu caracter se encuentra en el array"+contador+" veces");
//        }else{
//            System.out.println("Tu caracter no se encuentra en el array.");
//        }
        
       /*
11. Donat el mateix array anterior, compta quants són majúscules
(Character.isUpperCase(caracter)), quantes minúscules
(Character.isLowerCase(caracter)) i quants són dígits (Character.isDigit(caracter)).

*/
//       char[][] caracters = {{'a', 'B', '3', 'x'}, {'d', 'E', '7', 'a'}, {'Z', '1', 'u', 'm'}};
//
//int contadorMayusculas = 0;
//int contadorMinusculas = 0;
//int contadorDigitos = 0;
//
//for (int i = 0; i < caracters.length; i++) {
//    for (int j = 0; j < caracters[i].length; j++) {
//        if (Character.isUpperCase(caracters[i][j])) {
//            contadorMayusculas++;
//        } else if (Character.isLowerCase(caracters[i][j])) {
//            contadorMinusculas++;
//        } else if (Character.isDigit(caracters[i][j])) {
//            contadorDigitos++;
//        }
//    }
//}
//
//System.out.println("El total de mayúsculas es: " + contadorMayusculas);
//System.out.println("El total de minúsculas es: " + contadorMinusculas);
//System.out.println("El total de dígitos es: " + contadorDigitos);

/*
12. Tenim les respostes d’un examen tipus test emmagatzemades a un array de caràcters.
Pregunta l’usuari de quina pregunta vol consultar la resposta correcta i mostra-l
*/


//char[][] test = {
//    {'1', '2', '3', '4', '5', '6', '7', '8', '9'},
//    {'a', 'c', 'b', 'd', 'a', 'b', 'c', 'a', 'd'}
//};
//
//boolean encontrada = false;
//
//System.out.print("¿De qué pregunta quieres consultar la respuesta? (1-9): ");
//char pregunta = s.next().charAt(0);
//
//for (int j = 0; j < test[0].length; j++) {
//    if (test[0][j] == pregunta) {
//        System.out.println("La respuesta correcta de la pregunta " + pregunta + " es: " + test[1][j]);
//        encontrada = true;
//    }
//}
//
//if (!encontrada) {
//    System.out.println("Esa pregunta no existe en el test.");
//}

















//boolean c1 = true;
//        String nu = "";
//        Scanner s = new Scanner(System.in);
//        do {
//            System.out.print("Benvingut/da, introdueix el teu nom: ");
//            nu = s.nextLine();
//            System.out.print("Estàs segur? No podràs cambiar el teu nom [s/n] ");
//            char resp = s.next().charAt(0);
//            s.nextLine();
//            if (resp == 's' || resp == 'S') {
//                c1 = false;
//            } else if (resp == 'n' || resp == 'N') {
//                System.out.println("No passa res");
//            } else {
//                System.err.println("Opció incorrecta, benvinguda a l'easter egg");
//            }
//
//        } while (c1);
//        try { // No tinguis pressa amb aquest exàmen (o si la tens possa un 10 i acabaràs abans), si ho corregeixes fer-ho amb paciencia
//            TimeUnit.SECONDS.sleep(1);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//        String mu = Verde + nu + R;
//        c1 = true;
//        while (c1) {
//            System.out.println("""
//                               Introdueix a quina activitat vols anar %1$s:
//                               
//                               [ 1 ] Activitat 1
//                               [ 2 ] Activitat 2
//                               [ 3 ] Activitat 3
//                               [ 4 ] Activitat 4""".formatted(mu));
//
//            int act = 0;
//            try {
//                act = s.nextInt();
//                s.nextLine();
//                switch (act) {
//                    case 1 -> {
//                        int[] num = {12, 3, 15, 7, 1, 14, 9, 4, 11, 6, 2, 13, 5, 8, 10};
//                        boolean[] parell = new boolean[num.length]; // Així seguira funcionant si poses més nombres :D
//                        for (int i = 0; i < num.length; i++) {
//                            if (num[i] % 2 == 0) {
//                                parell[i] = true;
//                            } else {
//                                parell[i] = false;
//                            }
//                        }
//                        System.out.println("El resultat final és:");
//                        for (int i = 0; i < 10; i++) {
//                            System.out.println("El nombre en la psició " + i + " que te un valor de " + num[i] + " es parell???\n" + parell[i]);
//                        }
//                    }
//                    case 2 -> {
//                        String[] per = {"princep", "princesa", "poma", "casa", "compra", "pintura", "televisió"}; // Em recorda moltísim a una pràctica de clase onn habiem de cercar les paraules que comenáben per prin, que vas possar principat com a exemple
//                        char aux = 'a'; // m'ha fet il·lusió possar-li aquest nom
//                        System.out.println("Les paraules que comencen per P són:");
//                        for (int i = 0; i < per.length; i++) {
//                            aux = per[i].charAt(0);
//                            aux = Character.toLowerCase(aux);
//                            if (aux == 'p') {
//                                System.out.print(per[i] + " ");
//                            }
//                        }
//                    }
//                    case 3 -> {
//                        String[][] persona = {
//                            {"nom", "Paula"},
//                            {" cognom", "Gómez"}, // Quina casualitat, no?
//                            {"edat", "22"},
//                            {"telefon", "654789098"},
//                            {"email", "paula@gmai.com"}
//                        };
//                        boolean encontrado = false;
//                        System.out.print("Introdueix el valor que vols consultar " + mu + ": ");
//                        nu = s.nextLine();
//                        for (int i = 0; i < persona.length; i++) {
//                            if (persona[i][0].equalsIgnoreCase(nu)) {
//                                encontrado = true;
//                                System.out.println(persona[i][1]);
//                            }
//                        }
//                        if (!encontrado) {
//                            System.err.println("Error, no s'ha trobat el valor que cercaves " + mu);
//                        }
//                    }
//                    case 4 -> {
//                       
//                        char[][] lletres = {
//                            {'a', 'b', 'i'},
//                            {'i', 'a', 'u'},
//                            {'g', 'h', 'i'}
//                        };
//                        System.out.println("Els valors de l'Array són");
//                        for (int i = 0; i < lletres.length; i++) {
//
//                            for (int j = 0; j < lletres[i].length; j++) {
//                                System.out.println(lletres[i][j] + " ");
//                            }
//                        }
//                        System.out.println("Inserta una lletra " + mu + ": ");
//                        char aux = s.next().charAt(0);
//                        s.nextLine();
//                        System.out.println("Perfecte, el String abans del cambi és així; ");
//                        for (int i = 0; i < lletres.length; i++) {
//
//                            for (int j = 0; j < lletres[i].length; j++) {
//                                System.out.println(lletres[i][j] + " ");
//                            }
//                        }
//                        System.out.println("Resultat final: ");
//                        for (int i = 0; i < lletres.length; i++) {
//
//                            for (int j = 0; j < lletres[i].length; j++) {
//                                if (lletres[i][j] == aux) {
//                                    lletres[i][j] = '?';
//                                }
//                                System.out.println(lletres[i][j] + " ");
//                            }
//                        }
//                    }
//                    default ->
//                        c1 = false;
//                }
//            } catch (java.util.InputMismatchException e) {
//                System.out.println("No em petis així l'exàmen :c Saps que? ara no vull correcció");
//                c1 = false;
//            }
//        }
//       
//    }
//
//}

//Scanner s = new Scanner(System.in);
//        int menu = 0;
//        do{
//            System.out.println("Introdueix el exercici que vols revisar (1-4) (0 per sortir):");
//            menu = s.nextInt();
//            s.nextLine();
//            switch (menu){
//                case 1->{
//                    String[] arr = {"ampolla", "arbre", "boli", "full", "dossier", "fruita", "alfabet"};
//                    System.out.println("Introdueix una lletra per a mostrar totes les paraules que començin per aquesta:");
//                    String lletra = s.nextLine();
//                   
//                    for (int i = 0; i < arr.length; i++) {
//                        if (arr[i].charAt(0) == lletra.charAt(0)){
//                            System.out.println(arr[i]);
//                        }
//                    }
//                   
//                }
//                case 2->{
//                    int[] numeros = {12, 3, 15, 7, 1, 14, 9, 4, 18, 6, 2, 15, 5, 16, 24};
//                    int[] numeros2 = new int[15];
//                    for (int i = 0; i < numeros.length; i++) {
//                        if ((numeros[i] % 3) == 0) {
//                            numeros2[i] = 1;
//                        }else{
//                            numeros2[i] = 0;
//                        }
//                        if (i != numeros.length-1) {
//                          System.out.print(numeros2[i]+ ", ");  
//                        }else{
//                            System.out.println(numeros2[i]);
//                        }
//                       
//                    }
//                }case 3->{
//                    int[][] bidi = {{8,6,23,3},{1,2,3,5},{2,3,2,9},{6,4,5,7}};
//                    int contador = 0;
//                    int contador2 = 0;
//                    System.out.println("Introdueix un numero sencer");
//                    int numero = s.nextInt();
//                    s.nextLine();
//                    for (int i = 0; i < bidi.length; i++) {
//                        contador = 0;
//                        for (int j = 0; j < bidi[i].length; j++) {
//                           
//                            if (bidi[i][j] > numero){
//                                bidi[i][j] = 0;
//                                contador++;
//                                contador2++;
//                            }
//                        }
//                        System.out.println("Al array " + (bidi.length+1) + " s'han modificat " + contador + " elements.");
//                    }
//                    System.out.println("En total s'han modificat " + contador2 + " elements en total.");
//                }case 4->{
//                    String[][] dictionary = {{"Poma","Apple"},{"Finestra","Window"},{"Llibre","Book"},{"Teclat","Keyboard"},{"Aigua","Water"}};
//                    int punts = 0;
//                    String paraula = "";
//                    System.out.println("Introdueix la paraula en anglés d'aquestes en català:");
//                    for (int i = 0; i < dictionary.length; i++) {
//                        for (int j = 0; j < dictionary[i].length; j++) {
//                            if (j == 0) {
//                                System.out.print(dictionary[i][j] + " - ");
//                            }else{
//                                paraula = s.nextLine();
//                                if (paraula.equalsIgnoreCase(dictionary[i][j])){
//                                    punts = punts + 2;
//                                    System.out.println("Has encertat");
//                                }else{
//                                    System.out.println("Has fallat");
//                                }
//                            }
//                        }
//                    }
//                    System.out.println("Has tret un " + punts);
//                }
//            }
//        }while(menu > 0);
//    }
//   
//}
   }
    
}
