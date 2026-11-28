package Atividade4;

/**
 *
 * @author Bruno
 */
public class Atividade4{
public static void main(String[] args){
    int[] A = {2, 5, 7, 1, 9, 4, 3, 8, 6, 10};
    int pares = 0;

        for(int i = 0; i < A.length; i++){
            if(A[i] % 2 == 0){
            pares++;
            }
        }

        int impares = A.length - pares;
        double percPares = (double) pares / A.length * 100;
        double percImpares = (double) impares / A.length * 100;

        System.out.println("Percentual de elementos pares: " + percPares + "%");
        System.out.println("Percentual de elementos impares: " + percImpares + "%");
    }
}