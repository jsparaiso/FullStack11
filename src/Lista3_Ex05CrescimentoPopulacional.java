/*
Supondo que a população de um país A seja da ordem de 80000 habitantes com uma taxa anual de 
crescimento de 3% e que a população de B seja 200000 habitantes com uma taxa de crescimento 
de 1.5%. Faça um programa que calcule e escreva o número de anos necessários para que a 
população do país A ultrapasse ou iguale a população do país B, mantidas as taxas de crescimento.
 */
import java.util.Scanner;
public class Lista3_Ex05CrescimentoPopulacional {
    public static void main(String [] args){
        double popA = 0;
        double popB = 0;
        double taxaA = 0.03;
        double taxaB = 0.015;
        int anos = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe a população da cidade A :");
        popA = scanner.nextDouble();
        System.out.print("Informe a população da cidade B :");
        popB = scanner.nextDouble();

        while (popA < popB){
            popA = popA + (popA * taxaA);
            popB = popB + (popB * taxaB);
            anos = anos + 1;

        }
        System.out.println("Foram necessários " + anos + " anos para população de A ultrapassar a população de B");
        System.out.printf("População atual de A: %.0f pessoas %n", popA);
        System.out.println("População atual de B: " + (int) popB + " pessoas. ");
        scanner.close();
    }
}
