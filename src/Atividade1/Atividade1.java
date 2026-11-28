package Atividade1;


/**
 *
 * @author Bruno
 */

public class Atividade1{

public static void main(String[] args){
int[] A = {2, 5, 7, 1, 9, 4, 3, 8, 6, 10};
int[] B = new int[10];

    for (int i = 0; i < 10; i++){
       B[i] = A[i] * i;
      }

        System.out.print("Vetor A: ");
        for (int i = 0; i < 10; i++){
        System.out.print(A[i] + " ");
        }

        System.out.print("\nVetor B: ");
        for(int i = 0; i < 10; i++){
         System.out.print(B[i] + " ");
        }

        System.out.println();
    }
 }
