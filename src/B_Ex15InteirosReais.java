/*
 */
import java.util.Scanner;

public class B_Ex15InteirosReais {
    public static void main(String[] args) {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Informe o 1º número inteiro: ");
                int numeroInteiro01 = scanner.nextInt();
                System.out.print("Informe o 2º número inteiro: ");
                int numeroInteiro02 = scanner.nextInt();
                System.out.print("Informe o um número real: ");
                double numeroReal = scanner.nextDouble();
                System.out.println("1º Número inteiro informado: " + numeroInteiro01);
                System.out.println("2º Número inteiro informado: " + numeroInteiro02);
                System.out.println("Número real informado: " + numeroReal);
                double produto = (numeroInteiro01 * 2) * (numeroInteiro02 / 2.0); // 2.0 para garantir divisão real
              //  System.out.println("O produto do dobro do primeiro com metade do segundo é: " + produto);
                System.out.printf("O produto do dobro do 1º Número Inteiro %d com 2º Número Inteiro %d  é %.2f%n ", numeroInteiro01, numeroInteiro02, produto);               
                double soma = (numeroInteiro01 * 3) + numeroReal;
              //  System.out.println("A soma do triplo do primeiro com o terceiro é: " + soma);
                System.out.printf("A soma do triplo do primeiro númnero inteiro %d com o número real %.2f é %.2f%n", numeroInteiro01, numeroReal, soma);
                //double cubo = Math.pow(numeroReal, 3);
                double cubo = numeroReal * numeroReal * numeroReal;
             //   System.out.println("O terceiro elevado ao cubo é: " + cubo);
                System.out.printf("O númeto real %.2f elevado ao cubo é %.2f%n", numeroReal, cubo);
            }
    }
}
