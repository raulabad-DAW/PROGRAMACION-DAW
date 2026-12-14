/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package escaparaulabad;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author r.abad
 */
public class EscapaRaulAbad {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();

        int opcio = 0;
        do {
            try {
                System.out.println("""

                        === MENÚ PRINCIPAL ===
                        1. Lista de movimientos
                        2. Reglas
                        3. Jugar
                        4. Salir

                        Escoge una opción:
                        """);
                opcio = s.nextInt();
                s.nextLine();

                switch (opcio) {
                    case 1 -> {
                        System.out.println("""

                                ======MOVIMIENTOS======
                                W -> arriba
                                S -> abajo
                                D -> derecha
                                A -> izquierda
                                """);
                    }
                    case 2 -> {
                        System.out.println("""

                                ======REGLAS======
                                - El mapa es una cuadrícula de 5x5. Las X son paredes y los - son casillas libres para que muevas moverte libremente.
                                - Tu personaje (P) debe llegar al destino (D) para ganar.
                                - No puedes atravesar las paredes ni salirte del mapa. Si lo intentas, verás un
                                  mensaje de movimiento erróneo y podrás elegir otra dirección.
                                - Al empezar, eliges dónde colocar el personaje y el destino. Claramente no pueden estar sobre
                                  una pared ni en la misma casilla.
                                - Tras cada movimiento  que hagas, aparecerá un monstruo (M) en una casilla al azar del mapa.
                                  No aparece en paredes ni en el destino, pero sí puede aparecer justo encima de tu personaje.
                                - Si el monstruo aparece encima de tu personaje, pierdes. Sino, desaparece y volverá a
                                  aparecer en otra casilla tras tu siguiente movimiento.
                                - Un movimiento erróneo no hace aparecer al monstruo.
                                - Si llegas al destino antes de que el monstruo te sorprenda, ganas.
                                """);
                    }
                    case 3 -> {
                        // Mapa inicial: X son paredes y - son casillas libres.
                        // Se crea aquí dentro para que cada partida empiece con el mapa limpio.
                        char[][] mapa = {{'-', '-', '-', '-', '-'},
                        {'-', '-', '-', 'X', 'X'},
                        {'-', 'X', '-', '-', '-'},
                        {'X', '-', '-', '-', '-'},
                        {'-', '-', 'X', 'X', '-'}};

                        char personaje = 'P';
                        char destino = 'D';
                        char monstruo = 'M';

                        // Se muestra el mapa vacío con las guías numéricas (las guías no forman parte del array)
                        System.out.print("  ");
                        for (int i = 1; i < 6; i++) {
                            System.out.print(i + " ");
                        }
                        System.out.println("");
                        for (int i = 0; i < mapa.length; i++) {
                            System.out.print((i + 1) + " ");
                            for (int j = 0; j < mapa[i].length; j++) {
                                System.out.print(mapa[i][j] + " ");
                            }
                            System.out.println("");
                        }
                        System.out.println("");

                        System.out.println("Sigue las guías de números para saber donde colocar tu personaje y el destino final al que irá. Tu personaje irá marcado con una letra P y el destino al que irá con una D.");

                        // Se piden las posiciones iniciales y se repite la petición hasta que sean válidas.
                        // Se resta 1 porque las guías van del 1 al 5 y el array del 0 al 4.
                        int personajeFila;
                        int personajeColumna;
                        int destinoFila;
                        int destinoColumna;
                        boolean posicionesValidas;
                        do {
                            System.out.print("Donde quieres que inicie tu personaje? (fila): ");
                            personajeFila = s.nextInt() - 1;
                            s.nextLine();
                            System.out.print("Ahora dime la columna: ");
                            personajeColumna = s.nextInt() - 1;
                            s.nextLine();
                            System.out.println("Bien, ahora pasaremos a marcar el destino.");
                            System.out.print("Fila: ");
                            destinoFila = s.nextInt() - 1;
                            s.nextLine();
                            System.out.print("Columna: ");
                            destinoColumna = s.nextInt() - 1;
                            s.nextLine();

                            posicionesValidas = true;
                            if (personajeFila < 0 || personajeFila >= mapa.length
                                    || personajeColumna < 0 || personajeColumna >= mapa[0].length
                                    || destinoFila < 0 || destinoFila >= mapa.length
                                    || destinoColumna < 0 || destinoColumna >= mapa[0].length) {
                                System.out.println("Alguna posición está fuera del mapa (debe ser del 1 al 5). Vuelve a introducirlas.");
                                posicionesValidas = false;
                            } else if (mapa[personajeFila][personajeColumna] == 'X' || mapa[destinoFila][destinoColumna] == 'X') {
                                System.out.println("No puedes colocar el personaje ni el destino sobre una pared. Vuelve a introducirlos.");
                                posicionesValidas = false;
                            } else if (personajeFila == destinoFila && personajeColumna == destinoColumna) {
                                System.out.println("El personaje y el destino no pueden estar en la misma casilla. Vuelve a introducirlos.");
                                posicionesValidas = false;
                            }
                        } while (!posicionesValidas);

                        // Con las posiciones válidas, se colocan P y D en el mapa (una sola vez, antes de mostrarlo)
                        mapa[personajeFila][personajeColumna] = personaje;
                        mapa[destinoFila][destinoColumna] = destino;

                        char movimiento;
                        boolean perdido = false;
                        do {
                            // Se recarga el mapa con las posiciones actuales
                            System.out.print("  ");
                            for (int i = 1; i < 6; i++) {
                                System.out.print(i + " ");
                            }
                            System.out.println("");
                            for (int i = 0; i < mapa.length; i++) {
                                System.out.print((i + 1) + " ");
                                for (int j = 0; j < mapa[i].length; j++) {
                                    System.out.print(mapa[i][j] + " ");
                                }
                                System.out.println("");
                            }
                            System.out.println("");

                            System.out.print("Donde te quieres mover? ");
                            movimiento = Character.toLowerCase(s.next().charAt(0));
                            s.nextLine();

                            
                            int nuevaFila = personajeFila;
                            int nuevaColumna = personajeColumna;
                            boolean movimientoValido = true;

                            switch (movimiento) {
                                case 'w' -> nuevaFila--;
                                case 's' -> nuevaFila++;
                                case 'd' -> nuevaColumna++;
                                case 'a' -> nuevaColumna--;
                                default -> movimientoValido = false; // cualquier otra letra no es un movimiento
                            }

                            // Se comprueba que la nueva posición no se sale del mapa y no es una pared.
              
                            if (movimientoValido && (nuevaFila < 0 || nuevaFila >= mapa.length
                                    || nuevaColumna < 0 || nuevaColumna >= mapa[0].length
                                    || mapa[nuevaFila][nuevaColumna] == 'X')) {
                                movimientoValido = false;
                            }

                            if (movimientoValido) {
                                mapa[personajeFila][personajeColumna] = '-';
                                personajeFila = nuevaFila;
                                personajeColumna = nuevaColumna;
                                mapa[personajeFila][personajeColumna] = personaje;

                                // Ponemos Monstruo
                                if (personajeFila != destinoFila || personajeColumna != destinoColumna) {
                                    // Primero lo borramos de la casilla donde estab. 
                                    for (int i = 0; i < mapa.length; i++) {
                                        for (int j = 0; j < mapa[i].length; j++) {
                                            if (mapa[i][j] == monstruo) {
                                                mapa[i][j] = '-';
                                            }
                                        }
                                    }

                                     
                                    // Miramos si se puede caer en una casilla libre o encima del personaje. Y se repite si cae en una pared o en el destino.
                                    int monstruoFila;
                                    int monstruoColumna;
                                    do {
                                        monstruoFila = r.nextInt(mapa.length);
                                        monstruoColumna = r.nextInt(mapa[0].length);
                                    } while (mapa[monstruoFila][monstruoColumna] == 'X'
                                            || mapa[monstruoFila][monstruoColumna] == destino);

                                    // Si el monstruo ha aparecido encima del personaje, se pierde
                                    if (monstruoFila == personajeFila && monstruoColumna == personajeColumna) {
                                        perdido = true;
                                        System.out.println("¡El monstruo ha aparecido justo encima de tu personaje!");
                                    }
                                    mapa[monstruoFila][monstruoColumna] = monstruo;
                                }
                            } else {
                                // Fuera del mapa, pared o letra incorrecta: se vuelve a pedir la dirección
                                System.out.println("Movimiento erróneo. Elige otra dirección.");
                            }

                        } while (!perdido && (personajeFila != destinoFila || personajeColumna != destinoColumna));

                        if (perdido) {
                            System.out.println("Has perdido!");
                        } else {
                            System.out.println("Has ganado!");
                        }
                    }
                    case 4 -> {
                        System.out.println("Saliendo del juego... Hasta pronto!");
                    }
                    default -> {
                        System.out.println("Opción no contemplada.");
                    }
                }
            } catch (InputMismatchException ime) {
                System.err.println("Error: debes introducir un número.");
                s.nextLine();
            }
        } while (opcio != 4);
    }
}