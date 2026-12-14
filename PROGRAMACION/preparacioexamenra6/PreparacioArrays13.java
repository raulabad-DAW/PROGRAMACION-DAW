package PreparacioExamenRA6;

import java.util.Random;
import java.util.Scanner;

public class PreparacioArrays13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("Introdueix les files:");
        int files = sc.nextInt();
        sc.nextLine();
        System.out.println("Introdueix les columnes");
        int columnes = sc.nextInt();
        sc.nextLine();
        //int[][] matriu = {{1,0,0},{0,1,0},{0,0,1}};
        int[][] matriu = new int[files][columnes];
        for (int i = 0; i < matriu.length; i++) {
            for (int j = 0; j < matriu[i].length; j++) {
                matriu[i][j]=r.nextInt(0,2);
                System.out.print(matriu[i][j]);
            }
            System.out.println();
        }
        System.out.println("Comprovació si es identitat");
        if (files != columnes){
            System.out.println("La matriu no es identitat: numero de files i columnes diferent");
        }else{
            boolean identitat = true;
            for (int i = 0; i < matriu.length; i++) {
                for (int j = 0; j < matriu[i].length; j++) {
                    if(i==j) {
                        if(matriu[i][j]!=1) {
                            identitat = false;
                        }
                    }else {
                        if(matriu[i][j]!=0) {
                            identitat = false;
                        }
                    }
                }
            }
            if(identitat){
                System.out.println("Identitat");
            }else{
                System.out.println("No identitat");
            }
        }
    }
}
