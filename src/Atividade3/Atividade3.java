package Atividade3;

/**
 *
 * @author Bruno
 */
public class Atividade3{
public static void main(String[] args){
    int[] A = {2, 5, 7, 1, 9, 4, 3, 8, 6, 10};
    int soma = 0;

    for(int i = 0; i < 10; i++){
        soma += A[i];
        }

    System.out.println("Soma dos elementos do vetor A: " + soma);
    }
}