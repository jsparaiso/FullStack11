/*
A empresa Treina Recife remunera seus professores por hora, logo precisa que você escreva 
um programa que receba do teclado a quantidade de horas trabalhadas por um professor no mês 
e o valor da hora trabalhada. Calcular e exibir na tela o valor que o professor irá receber naquele 
mês. 
 */
import java.util.Scanner;
public class Ex09Salario {
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Informe a quantidade de horas trabalhadas : ");
        double horasTrabalhadas = scanner.nextDouble();
        System.out.print ("Informe o valor da hora trabalhada (R$) :");
        double valorHoraTrabalhada = scanner.nextDouble();
        double salario = (horasTrabalhadas * valorHoraTrabalhada);
        System.out.printf("O salário do professor no mês é R$ %.2f%n  ", salario);
        scanner.close();

    }
}
