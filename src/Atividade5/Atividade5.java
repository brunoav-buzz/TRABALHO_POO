package Atividade5;

import java.util.Scanner;
/**
 *
 * @author Bruno
 */

public class Atividade5{
public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double[] Nota1 = new double[10];
        double[] Nota2 = new double[10];
        double[] Result = new double[10];

        for(int i = 0; i < 10; i++){
         System.out.print("Digite a nota 1 do aluno " + (i + 1) + ": ");
         Nota1[i] = sc.nextDouble();
         System.out.print("Digite a nota 2 do aluno " + (i + 1) + ": ");
         Nota2[i] = sc.nextDouble();
        }

        for(int i = 0; i < 10; i++){
        Result[i] = (Nota1[i] + Nota2[i]) / 2;
        }

        System.out.println();
        for(int i = 0; i < 10; i++){
          String situacao;
          if (Result[i] >= 7){
          situacao = "aprovado";
          }else{
          situacao = "reprovado";
          }
          System.out.printf("Aluno %d - Media: %.2f - %s%n", (i + 1), Result[i], situacao);
            
            
        }
        
    }
}