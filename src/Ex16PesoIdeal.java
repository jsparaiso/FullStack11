/*
Tendo como dado de entrada à altura (h) de uma pessoa, construa um algoritmo que calcule 
seu peso ideal, utilizando as seguintes fórmulas:
a) Para homens: (72.7*h) - 58
b) Para mulheres: (62.1*h) - 44.7
 */
import java.util.Scanner;
public class Ex16PesoIdeal {
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Informme a alturan da pessoa em centimetros :");
        double alturaPessoa = scanner.nextDouble();
        System.out.print("Informe o sexo da pessoa (M/F) :");
        char sexoPessoa = scanner.next().toUpperCase().charAt(0);
        if (sexoPessoa == 'M') {
            double pesoIdealHomem = (72.7 * alturaPessoa) - 58;
            System.out.printf("O peso ideal para um homem de altura %.2f cm é : %.2f kg %n", alturaPessoa, pesoIdealHomem);
        } else if (sexoPessoa == 'F') {
            double pesoIdealMulher = (62.1 * alturaPessoa) - 44.7;
            System.out.printf("O peso ideal para uma mulher de altura %.2f cm é : %.2f kg %n", alturaPessoa, pesoIdealMulher);
        } else {
            System.out.println("Sexo inválido. Por favor, informe M para masculino ou F para feminino.");
        }   
        scanner.close();

    }
}
