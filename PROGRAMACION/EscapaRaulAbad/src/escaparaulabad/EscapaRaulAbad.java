/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package escaparaulabad;

import java.io.PrintStream;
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
        char[][] mapa = {{'-', '-', '-', '-', '-'},
        {'-', '-', '-', 'X', 'X'},
        {'-', 'X', '-', '-', '-'},
        {'X', '-', '-', '-', '-'},
        {'-', '-', 'X', 'X', '-'}};

        char personaje = 'P';
        char destino = 'D';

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
        System.out.print("Donde quieres que inicie tu personaje? (fila): ");
        int personajeFila = s.nextInt() - 1;
        s.nextLine();
        System.out.print("Ahora dime la columna: ");
        int personajeColumna = s.nextInt() - 1;
        s.nextLine();
        System.out.println("Bien, ahora pasaremos a marcar el destino.");
        System.out.print("Fila: ");
        int destinoFila = s.nextInt() - 1;
        s.nextLine();
        System.out.print("Columna: ");
        int destinoColumna = s.nextInt() - 1;
        s.nextLine();

        mapa[personajeFila][personajeColumna] = personaje;
        mapa[destinoFila][destinoColumna] = destino;

        System.out.print("  ");
        for (int i = 1; i < 6; i++) {
            System.out.print(i + " ");
        }

        char movimiento;
        do {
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
            System.out.println("Ahora bien, explicaremos la lista de movimientos:");
            System.out.println(
                    """
                    
                    
            ======MOVIMIENTOS======
            W -> arriba
            S -> abajo
            D-> derecha
            A -> izquierda
            
            """);
            System.out.print("Donde te quieres mover?: ");
            movimiento = s.next().charAt(0);
            s.nextLine();
            mapa[personajeFila][personajeColumna]='-';

            switch (movimiento) {
                case 'w' -> {
                    if(mapa[personajeFila-1][personajeColumna] != 'X'){
                        personajeFila--;
                    }
                }
                case 's' -> {
                    personajeFila++;
                }
                case 'd' -> {
                    personajeColumna++;

                }
                case 'a' -> {
                    personajeColumna--;

                }
                
                
            

          default->{
                    if (movimiento!='w' || movimiento!='s'|| movimiento!='d'|| movimiento!='a') {
                        System.out.println("Movimiento incorrecto. ");
                    }
                    
                }
                   
            }
            mapa[personajeFila][personajeColumna]= personaje;
            
            
            
            if (personajeFila == destinoFila || personajeColumna == destinoColumna) {
                System.out.println("Felicidades! Has llegado a tu destino!");
              
            }

        
    }

while (personajeFila != destinoFila || personajeColumna != destinoColumna);

    }

}
