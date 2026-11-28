package Atividade6;


import java.util.Scanner;
/**
 *
 * @author Bruno
 */

public class Atividade6 {

    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
        int[] A = new int[6];
        int[] B = new int[6];

        for(int i = 0; i < 6; i++){
        System.out.print("Digite o valor " + i + " do vetor A: ");
        A[i] = sc.nextInt();
        }
        for(int i = 0; i < 6; i++){
        if(A[i] % 2 == 0){
          B[i] = 1;
          }else{
          B[i] = 0;
         }
        }
        System.out.println("Vetor B:");
        for(int i = 0; i < 6; i++){
        System.out.println(B[i]);
        }
    }
}