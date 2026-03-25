/*
A empresa Treina Recife remunera seus professores por hora, logo precisa 
que você escreva um programa que receba do teclado a quantidade de 
horas trabalhadas por um professor no mês e o valor da hora trabalhada. 
Calcular e exibir na tela o valor que o professor irá receber naquele mês. 
 */
import java.util.Scanner;

public class B_Ex03SalarioProfessor {
    public static void main (String args[]){
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Informe a quantidade de horas trabalhadas no mês: ");
            int horasTrabalhadas = scanner.nextInt();
            System.out.print("Informe o valor da hora trabalhada : ");
            double valorHoraTrabalhada = scanner.nextDouble();
            double salarioProfessorMes = horasTrabalhadas * valorHoraTrabalhada;
            System.out.println("O Salário Mensal do Professor no mês é : " + salarioProfessorMes);
            System.out.println("Horas Trabalhadas : " + horasTrabalhadas);
            System.out.println("Valor da Hora Trabalhada é : " + valorHoraTrabalhada);
            System.out.printf("O total a receber é: R$%.2f%n", salarioProfessorMes);   
        } 
    }
}
