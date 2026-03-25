/*
Escreva um programa que receba um array de 5 números inteiros, calcule e exiba a soma e a média 
dos valores armazenados no array.
*/
import java.util.Scanner;
public class lista4_Ex02_SomaMedia {
    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        int i = 0;
        int [] numeros = new int [5];
        int soma = 0;
        double media = 0;
        System.out.println("Informe 5 números inteiros !");
        for (i = 0; i < numeros.length; i++){
            System.out.print("Digite o " + (i + 1) + "º Número ");
            numeros[i] = scanner.nextInt();
            soma = soma + numeros[i];
        }
        media = (double) soma / numeros.length;
        System.out.println("Soma dos Números : " + soma);
        
        System.out.printf("Média dos Números : %.2f%n" , media);
        scanner.close();
    }
}
