package Atividade10;

import java.util.Scanner;
/**
 *
 * @author Bruno
 */
public class Atividade10{
public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int[][] M = new int[3][3];
        int pares = 0;
        int impares = 0;

        
        for (int i = 0; i < 3; i++){
        for (int j = 0; j < 3; j++){
        System.out.print("Digite o valor da linha " + i + " coluna " + j + ": ");
        M[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Matriz:");
        for(int i = 0; i < 3; i++){
        for(int j = 0; j < 3; j++){
         System.out.print(M[i][j] + "\t");
           if(M[i][j] % 2 == 0){
            pares++;
            }else{
            impares++;
            }
        }
        System.out.println();
        }
        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de impares: " + impares);
    }
}
