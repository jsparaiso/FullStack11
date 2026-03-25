/*
EX03 - Soma
Faça um Programa que peça dois números e imprima a soma.
 */

import java.util.Scanner;

public class Ex03Soma { 
public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
    System.out.print("Digite o 1º Número Inteiro:");
    int numero01 = scanner.nextInt();
    System.out.print("Digite o 2º Número Inteiro:");
    int numero02 = scanner.nextInt();
    int soma = numero01 + numero02;
    System.out.println("A soma do 1º Número : " + numero01 + " com o 2º Número : " + numero02 + " é :" + soma);
    scanner.close(); // boa prática fechar o scanner
     }
    }
}
