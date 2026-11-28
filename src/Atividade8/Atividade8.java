package Atividade8;

import java.util.Scanner;

/**
 *
 * @author Bruno
 */

public class Atividade8{
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    double[][] M = new double[2][5];

        for(int i = 0; i < 2; i++){
            for (int j = 0; j < 5; j++){
            System.out.print("Digite o valor da linha " + i + " coluna " + j + ": ");
            M[i][j] = sc.nextDouble();
            }
        }
        System.out.println("Matriz:");
        for(int i = 0; i < 2; i++){
         for(int j = 0; j < 5; j++){
            System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
