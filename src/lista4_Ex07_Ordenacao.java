/*
Desenvolva um programa que receba 10 números inteiros e os armazene em um array. O programa 
deve ordenar os números em ordem crescente e exibir o array ordenado.
*/
import java.util.Scanner;
import java.util.Arrays;

public class lista4_Ex07_Ordenacao {
    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe 10 números inteiros !");
        int [] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++){
            System.out.print("Informe o " + (i+ 1) + "º número ");
            numeros[i] = scanner.nextInt();
        }
        Arrays.sort(numeros);
        System.out.print(Arrays.toString(numeros));
        //for (int j = 0; j < 10; j++){
        //    System.out.print(numeros[j] + " ");
       //}
        scanner.close();
        
    }

}
