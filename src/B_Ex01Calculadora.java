/*
Faça um programa que leia dois números inteiros e calcule a soma, a 
subtração, a divisão e a multiplicação entre eles.
 */
import java.util.Scanner;
public class B_Ex01Calculadora {
    public static void main(String[] args) {    
    try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Informe o 1º Número : ");
        Double numero01 = scanner.nextDouble();
        System.out.print("Informe o 2º Número : ");
        Double numero02 = scanner.nextDouble();
        Double soma = numero01 + numero02;  
        Double subtracao = numero01 - numero02; 
        Double multiplicacao = numero01 * numero02;
        Double divisao = numero01 / numero02;
        System.out.println ("A soma dos Números informados é : " + soma);
        System.out.println (" A Subtração entre os Núemros informados é :" + subtracao);
        System.out.println (" A Multiplicação entre os Números informados é :" + multiplicacao);
        System.out.println (" A Divisão entre os Números informados é : " + divisao);
    }
  }
}
