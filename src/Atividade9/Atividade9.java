package Atividade9;

import java.util.Random;
/**
 *
 * @author Bruno
 */
public class Atividade9{

    public static void main(String[] args){
    Random rand = new Random();
            
        int[][] M = new int[4][4];
        int maior = -1;
        int linhaMaior = 0;
        int colMaior = 0;

        System.out.println("Matriz gerada:");
        
        for (int i = 0; i < 4; i++){
        for (int j = 0; j < 4; j++){
        M[i][j] = rand.nextInt(10);
        
        System.out.print(M[i][j] + "\t");

            if(M[i][j] > maior){
            maior = M[i][j];
            linhaMaior = i;
            colMaior = j;
            }
            }
        System.out.println();
        }
        System.out.println("Maior numero: " + maior);
        System.out.println("Posicao: linha " + linhaMaior + ", coluna " + colMaior);
    }
}