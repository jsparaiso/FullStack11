/*
Desenvolva um programa que receba uma palavra do usuário e a armazene em um array de 
caracteres. O programa deve verificar se a palavra é um palíndromo (ou seja, se é igual quando lida 
de trás para frente) e exibir o resultado.
*/
import java.util.Scanner;
public class lista4_Ex03_Palindromo {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        String texto = new String();
        System.out.print("Informe uma palavra ou frase");
        texto = scanner.nextLine();
        boolean simPalindromvo = true;
        String textoLimpo = texto.replace(" ", "").toLowerCase();
        char[] caracter = textoLimpo.toCharArray();
        int textoTotal = caracter.length;
        for (int i = 0; i < caracter.length; i++){
             if (caracter[i] != caracter[textoTotal - 1 - i]) {
                simPalindromo = false;
                break;
            }
        }
        System.out.println("Palavra/texto original: " + texto);
        if (simPalindromo) {
            System.out.println("Situação: É um palíndromo");
        } else {
            System.out.println("Situação: Não é um palíndromo!");
        }

        scanner.close();

    }
}
