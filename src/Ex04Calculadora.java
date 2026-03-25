
/*
EX04 – Calculadora
Faça um programa que leia dois números inteiros e calcule a soma, a subtração, a divisão e 
a multiplicação entre eles. Ao final exiba os valores
 */
import java.util.Scanner;

public class Ex04Calculadora {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner (System.in)){
            System.out.print("Informe o 1º Número : ");
            int numero01 = scanner.nextInt();
            System.out.print("Informe o 2º Número : ");
            int numero02 = scanner.nextInt();
            int soma = numero01 + numero02;
            int subtracao = numero01 - numero02;   
            int multiplicacao = numero01 * numero02;
            double divisao = ((double) numero01 / (double) numero02);
            System.out.println ("A soma dos Números informados é : " + soma);
            System.out.println (" A Subtração entre os Núemros informados é :" + subtracao);
            System.out.println (" A Multiplicação entre os Números informados é :" + multiplicacao);
            System.out.println (" A Divisão entre os Números informados é : " + divisao);
            scanner.close(); // boa prática fechar o scanner    
        }
    }
}
