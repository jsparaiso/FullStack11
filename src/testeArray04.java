/*
Implemente um programa que receba 8 numeros interios e os armazene em um array. 
Depois dosso, o porgrama deve encontrar e exibir o maior e o menor valor.
*/
import java.util.Scanner;
public class testeArray04 {
   public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[] numeros = new int[8];
    int menorNumero = Integer.MAX_VALUE;
    int maiorNumero = Integer.MIN_VALUE;

    System.out.println("Informe 08 números inteiros : ");
  
    for (int i = 0; i < numeros.length; i++){
            System.out.print ("Número " + (i + 1) + " : ");
            numeros[i] = scanner.nextInt();
    }
     for (int i = 0; i < numeros.length; i++){
        if (numeros[i] > maiorNumero){
            maiorNumero = numeros[i];
        }
      if (numeros[i] < menorNumero){
            menorNumero = numeros[i];
        }
     }
     System.out.println("Menor numero: " + menorNumero);
     System.out.println("Maior numero: " + maiorNumero);
   } 
}
