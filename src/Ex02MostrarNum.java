/*
EX02 – Mostrar Número
Faça um Programa que peça um número e então mostre a mensagem:
O número informado foi [número].
 */
import java.util.Scanner;

public class Ex02MostrarNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Por favor, digite um número: ");
        int numero = scanner.nextInt();
        System.out.println("O número informado foi " + numero + ".");
        scanner.close(); // boa prática fechar o scanner
    }
}
