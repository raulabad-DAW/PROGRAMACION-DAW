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
public class FuncionesconRertorno {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    
    public static int absoluto (int numero){
        if (numero>0) {
            System.out.println(numero);
        }else{
            numero = -(numero);
        }
        return numero;
        
    }
    
    public static double mulDoble (double numero){
        numero = numero*2;
       
        return numero;
    }
    
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        /*
        Retorn1: Escriu una funció que retorni el valor absolut d’un número. Fes dues crides
des del main: amb el número -5 i amb el número 12.

        */
//        int valorAbsoluto = absoluto(-5);
//        System.out.println("El valor absoluto de -5 es: "+valorAbsoluto);
//        
//        valorAbsoluto =absoluto(12);
//        System.out.println("El valor absoluto de 12 es: "+valorAbsoluto);

/*
• Retorn2: Fes una funció de nom duplicar, que multipliqui el número sencer que rep per
paràmetre per 2 i el retorni. Crida-la des del main amb el número 3. Després demana
un número a l’usuari i torna a cridar la funció amb aquest número.
*/
//double multiplica = mulDoble(3);
//        System.out.println("El 3 multiplicado por 2 es: "+multiplica);
//        
//        System.out.print("Dime un número: ");
//        double numUsuario = s.nextDouble();
//        s.nextLine();
//        multiplica = mulDoble(numUsuario);
//        System.out.println("Tu número multiplicado por 2 es: "+multiplica);

/*
• Retorn3: Utilitza la funció duplicar de l'exercici 2. Al main, fes una crida que calculi el
quàdruple d'un número (per exemple, 5) cridant a la funció duplicar dues vegades.
*/
System.out.print("Dime un número: ");
        double numUsuario = s.nextDouble();
        s.nextLine();
double per4 = mulDoble(mulDoble(numUsuario));
        System.out.println("Tu número por 4 es: "+per4);
        
        
        
    }
    
    
}
