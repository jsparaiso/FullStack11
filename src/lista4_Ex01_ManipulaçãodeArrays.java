/*
Crie um programa que receba 10 números inteiros e os armazene em um array. Em seguida, o 
programa deve exibir os números na ordem inversa à que foram inseridos
*/
import java.util.Scanner;
public class lista4_Ex01_ManipulaçãodeArrays {
    public static void main (String[] args){
        int [] numeros = new int[10];
        int i = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite 10 números interiros !");
        for (i = 0; i < numeros.length; i++){
            System.out.println("Informe o " + (i + 1) + "º número inteiro : ");
            numeros[i] = scanner.nextInt();
        }
        for (i = numeros.length - 1; i >= 0; i--){
            System.out.print(numeros[i] + " ");
        }
        scanner.close();
    }
}
