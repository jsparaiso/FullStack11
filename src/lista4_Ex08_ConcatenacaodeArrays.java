/*
Escreva um programa que receba dois arrays de inteiros, cada um com 5 elementos, e crie um novo 
array
*/
import java.util.Scanner;
import java.util.Arrays;
public class lista4_Ex08_ConcatenacaodeArrays {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        int [] arrayA = new int[5];
        int [] arrayB = new int[5];
        int [] arrayC = new int[arrayA.length + arrayB.length];

        System.out.println("Informe 5 números de inteiros para o 1º Array !");
        for (int i = 0; i < arrayA.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número do 1º Array");
            arrayA[i] = scanner.nextInt();
        }

        System.out.println("Informe 5 números de inteiros para o 2º Array !");
        for (int i = 0; i < arrayB.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número do 2º Array");
            arrayB[i] = scanner.nextInt();

        }
        System.out.println(Arrays.toString(arrayA));
        System.out.println(Arrays.toString(arrayB));
        arrayC = Arrays.copyOf(arrayA, arrayA.length);
        arrayC = Arrays.copyOf(arrayB, arrayB.length);
        System.out.println(Arrays.toString(arrayC));
        scanner.close();
    }
    
}
