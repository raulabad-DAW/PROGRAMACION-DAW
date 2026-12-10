/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arraysraulabad;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author r.abad
 */
public class ArraysRaulAbad {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int opcio = 0;

        do {
            try {
                System.out.println("""
                                   
                        Elige una opción. (Solo el número).
                                   
                        === MENÚ PRINCIPAL ===
                        1. Cálculo del DNI / NIE
                        2. Ordenar nombres de estudiantes
                        3. Inventario de tienda
                        4. Ruleta de casino
                        5. Salir
                                   
                        Escoge una opción:
                        """);
                opcio = s.nextInt();
                s.nextLine();

                switch (opcio) {
                    case 1 -> {
                        System.out.println("======CÁLCULO DNI / NIE======");
                        String[] lletra = {"T", "R", "W", "A", "G", "M", "Y", "F", "P", "D", "X", "B", "N", "J", "Z", "S", "Q", "V", "H", "L", "C", "K", "E"};
                        try {
                            System.out.print("DNI o NIE: ");
                            String DNIoNIE = s.nextLine();

                            if (DNIoNIE.equalsIgnoreCase("DNI")) {
                                System.out.print("Introduce tu DNI (sin letra): ");
                                int identifDNI = s.nextInt();
                                s.nextLine();

                                if (identifDNI < 0 || identifDNI > 99999999) {
                                    throw new IllegalArgumentException("Error: el DNI debe tener como máximo 8 números positivos.");
                                }

                                int calculDNI = identifDNI % 23;
                                String lletraDNI = lletra[calculDNI];

                                System.out.println("Tu DNI completo es " + identifDNI + lletraDNI);

                            } else if (DNIoNIE.equalsIgnoreCase("NIE")) {
                                System.out.print("Introduce la letra inicial de tu NIE (X, Y o Z): ");
                                String textoInicial = s.nextLine().toUpperCase();

                                if (textoInicial.length() != 1) {
                                    throw new IllegalArgumentException("Error: debes introducir solo una letra (X, Y o Z).");
                                }

                                char lletraInicial = textoInicial.charAt(0);
                                int numInicial;

                                switch (lletraInicial) {
                                    case 'X' -> numInicial = 0;
                                    case 'Y' -> numInicial = 1;
                                    case 'Z' -> numInicial = 2;
                                    default -> throw new IllegalArgumentException("Error: la letra inicial debe ser X, Y o Z.");
                                }

                                System.out.print("Introduce los 7 dígitos de tu NIE: ");
                                int identifNIE = s.nextInt();
                                s.nextLine();

                                if (identifNIE < 0 || identifNIE > 9999999) {
                                    throw new IllegalArgumentException("Error: el NIE debe tener como máximo 7 números positivos.");
                                }

                                int calculNIE = (numInicial * 10000000 + identifNIE) % 23;
                                String lletraNIE = lletra[calculNIE];

                                System.out.println("Tu NIE completo es " + lletraInicial + identifNIE + lletraNIE);

                            } else {
                                throw new IllegalArgumentException("Error: debes escribir DNI o NIE.");
                            }

                        } catch (InputMismatchException ime) {
                            System.err.println("Error: No puedes introducir una letra.");
                            s.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.err.println(e.getMessage());
                        }
                    }

                    case 2 -> {
                        System.out.println("======PROGRAMA ESTUDIANTES======");
                        System.out.println("A continuación te pediré el nombre de 5 estudiantes:");
                        String[] estudiantes = new String[5];

                        try {
                            for (int i = 0; i < estudiantes.length; i++) {
                                System.out.print("Estudiante " + (i + 1) + ": ");
                                String nom = s.nextLine();

                                if (nom.equals("")) {
                                    throw new IllegalArgumentException("Error: el nombre no puede estar vacío.");
                                }

                                for (int j = 0; j < nom.length(); j++) {
                                    char c = nom.charAt(j);
                                    if (!Character.isLetter(c) && c != ' ') {
                                        throw new IllegalArgumentException("Error: el nombre solo puede contener letras (sin números ni símbolos).");
                                    }
                                }

                                estudiantes[i] = nom;
                            }
                            System.out.print("Lista original: "); // mostramos lista array antes de ordenar
                            for (int i = 0; i < estudiantes.length; i++) {
                                System.out.print(estudiantes[i]);
                                if (i < estudiantes.length - 1) {
                                    System.out.print(", ");
                                }
                            }
                            System.out.println();

                            
                            Arrays.sort(estudiantes);// ordenamos alfabéticamente

                            
                            System.out.println("Quieres los nombres ordenados en orden alfabético ascendente o descendente?");//preguntamos orden 
                            String pregunta = s.nextLine();

                            if (pregunta.equalsIgnoreCase("ascendente")) {
                                System.out.print("Lista ascendente: ");
                                for (int i = 0; i < estudiantes.length; i++) {
                                    System.out.print(estudiantes[i]);
                                    if (i < estudiantes.length - 1) {
                                        System.out.print(", ");
                                    }
                                }
                                System.out.println();

                            } else if (pregunta.equalsIgnoreCase("descendente")) {
                                System.out.print("Lista descendente: ");
                                for (int i = estudiantes.length - 1; i >= 0; i--) {
                                    System.out.print(estudiantes[i]);
                                    if (i > 0) {
                                        System.out.print(", ");
                                    }
                                }
                                System.out.println();

                            } else {
                                throw new IllegalArgumentException("Error: debes escribir 'ascendente' o 'descendente'.");
                            }

                        } catch (IllegalArgumentException e) {
                            System.err.println(e.getMessage());
                        }
                    }

                    case 3 -> {
                        System.out.println("======INVENTARIO======");
                        Random r = new Random();
                        String[] productos = {"Teclado", "Ratón", "Monitor", "Auriculares", "Webcam", "Micrófono", "Disco SSD", "Memoria RAM"};
                        double[] precios = {45.50, 22.00, 189.99, 59.95, 39.00, 75.00, 64.50, 49.90};
                        int[] unidades = new int[8];

                        double valorTotal = 0;

                        for (int i = 0; i < productos.length; i++) {
                            unidades[i] = r.nextInt(0, 16); // Valores random entre 0 y 15
                            System.out.println(productos[i] + ": " + precios[i] + " € (" + unidades[i] + " u.)");
                            valorTotal += precios[i] * unidades[i];
                        }

                        System.out.println("Valor total del almacén: " + valorTotal + " €");

                        
                        System.out.println("\nALERTAS DE STOCK (menos de 5 unidades):");// hacemos alertas de stock (menos de 5 unidades)
                        boolean hayAlertas = false;
                        for (int i = 0; i < productos.length; i++) {
                            if (unidades[i] < 5) {
                                System.out.println("- " + productos[i] + ": solo quedan " + unidades[i] + " unidades.");
                                hayAlertas = true;
                            }
                        }
                        if (!hayAlertas) {
                            System.out.println("No hay ningún producto con stock bajo.");
                        }
                    }

                    case 4 -> {
                        System.out.println("======RULETA DE CASINO======");
                        Random r = new Random();
                        String[] colores = new String[37];
                        colores[0] = "verde";

                        
                        for (int i = 1; i < colores.length; i++) {// Rellenamos el array de colores con un for 
                            if (i >= 1 && i <= 10) {
                                if (i % 2 == 0) {
                                    colores[i] = "negro";
                                } else {
                                    colores[i] = "rojo";
                                }
                            } else if (i >= 11 && i <= 18) {
                                if (i % 2 != 0) {
                                    colores[i] = "negro";
                                } else {
                                    colores[i] = "rojo";
                                }
                            } else if (i >= 19 && i <= 28) {
                                if (i % 2 == 0) {
                                    colores[i] = "negro";
                                } else {
                                    colores[i] = "rojo";
                                }
                            } else { // del 29 al 36
                                if (i % 2 != 0) {
                                    colores[i] = "negro";
                                } else {
                                    colores[i] = "rojo";
                                }
                            }
                        }

                        try {
                            System.out.print("Qué tipo de apuesta quieres hacer? (Paridad / Color / Número): ");
                            String tipoApuesta = s.nextLine();

                            boolean acertado = false;
                            String apuestaParidad = "";
                            String apuestaColor = "";
                            int apuestaNumero = -1;

                            if (tipoApuesta.equalsIgnoreCase("Paridad")) {
                                System.out.print("Apuestas a par o impar?: ");
                                apuestaParidad = s.nextLine();

                                if (!apuestaParidad.equalsIgnoreCase("par") && !apuestaParidad.equalsIgnoreCase("impar")) {
                                    throw new IllegalArgumentException("Error: solo puedes apostar a 'par' o 'impar'.");
                                }

                            } else if (tipoApuesta.equalsIgnoreCase("Color")) {
                                System.out.print("Apuestas a rojo, negro o verde?: ");
                                apuestaColor = s.nextLine();

                                if (!apuestaColor.equalsIgnoreCase("rojo") && !apuestaColor.equalsIgnoreCase("negro") && !apuestaColor.equalsIgnoreCase("verde")) {
                                    throw new IllegalArgumentException("Error: solo puedes apostar a 'rojo', 'negro' o 'verde'.");
                                }

                            } else if (tipoApuesta.equalsIgnoreCase("Número") || tipoApuesta.equalsIgnoreCase("Numero")) {
                                System.out.print("Apuesta a un número del 0 al 36: ");
                                apuestaNumero = s.nextInt();
                                s.nextLine();

                                if (apuestaNumero < 0 || apuestaNumero > 36) {
                                    throw new IllegalArgumentException("Error: el número debe estar entre 0 y 36.");
                                }

                            } else {
                                throw new IllegalArgumentException("Error: tipo de apuesta no válido. Escribe Paridad, Color o Número.");
                            }

                            
                            int numeroAleatori = r.nextInt(0, 37);// Giramos la ruleta (número random del 0 al 36)
                            String colorGanador = colores[numeroAleatori];

                            System.out.println("La bola ha caído en el número " + numeroAleatori + " (" + colorGanador + ").");

                            
                            if (tipoApuesta.equalsIgnoreCase("Paridad")) {// Comprobamos acierto
                                if (numeroAleatori != 0) {
                                    if (apuestaParidad.equalsIgnoreCase("par") && numeroAleatori % 2 == 0) {
                                        acertado = true;
                                    } else if (apuestaParidad.equalsIgnoreCase("impar") && numeroAleatori % 2 != 0) {
                                        acertado = true;
                                    }
                                }
                            } else if (tipoApuesta.equalsIgnoreCase("Color")) {
                                if (apuestaColor.equalsIgnoreCase(colorGanador)) {
                                    acertado = true;
                                }
                            } else {
                                if (apuestaNumero == numeroAleatori) {
                                    acertado = true;
                                }
                            }

                            if (acertado) {
                                System.out.println("Enhorabuena! Has ganado la apuesta!");
                            } else {
                                System.out.println("Lo siento, has perdido la apuesta.");
                            }

                        } catch (InputMismatchException ime) {
                            System.err.println("Error: No puedes introducir una letra.");
                            s.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.err.println(e.getMessage());
                        }
                    }

                    case 5 -> {
                        System.out.println("Saliendo del menú...");
                    }

                    default -> {
                        System.out.println("Opción no contemplada.");
                    }
                }

            } catch (InputMismatchException ime) {
                System.err.println("Error: No puedes introducir una letra.");
                s.nextLine();
            }

        } while (opcio != 5);
    }
}
