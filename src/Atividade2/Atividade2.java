package Atividade2;

/**
 *
 * @author Bruno
 */
public class Atividade2{
 public static void main(String[] args) {
 int[] A = {2, 5, 7, 1, 9, 4, 3, 8, 6, 10};
 int[] B = {1, 3, 2, 6, 4, 8, 5, 7, 9, 1};
 int[] C = new int[10];

    for (int i = 0; i < 10; i++){
    C[i] = A[i] + B[i];
    }

    System.out.print("Vetor A: ");
    for (int i = 0; i < 10; i++){
    System.out.print(A[i] + " ");
      }

    System.out.print("\nVetor B: ");
    for (int i = 0; i < 10; i++){
    System.out.print(B[i] + " ");
        }

    System.out.print("\nVetor C: ");
    for (int i = 0; i < 10; i++){
    System.out.print(C[i] + " ");
    }

        System.out.println();
    }
}

