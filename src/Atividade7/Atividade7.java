package Atividade7;

import java.util.Scanner;
/**
 *
 * @author Bruno
 */
public class Atividade7{

public static void main(String[]args){
    
Scanner sc = new Scanner(System.in);
    int[] v = new int[10];
        
    for(int i = 0; i < 10; i++){
        System.out.print("Digite o valor " + (i + 1) + ": ");
        v[i] = sc.nextInt();
        }
        for(int i = 0; i < 9; i++){
        for (int j = 0; j < 9 - i; j++){
            if(v[j] > v[j + 1]){
            int aux = v[j];
            v[j] = v[j + 1];
            v[j + 1] = aux;
             }
            }
        }
        System.out.println("Vetor ordenado:");
        for(int i = 0; i < 10; i++){
        System.out.println(v[i]);
        }
    }
}