/*
Faça um programa que peça uma nota, entre zero e dez. Mostre uma mensagem caso o valor seja 
inválido e continue pedindo até que o usuário informe um valor válido.
 */
import java.util.Scanner;
public class Lista3_Ex01_NumValido {
    public static void main (String [] args){
        int numero = 0;
        boolean valido = false;
        Scanner scanner = new Scanner(System.in);
        while (valido == false){
            System.out.println ("Informe um número válido emntre 0 e 10");
            numero = scanner.nextInt();
            if (numero < 0 || numero > 10){
                valido = false;
                System.out.println("O número " + numero + " é Inválido !");
            }else{
                valido = true;
            }
        }
       scanner.close();
    }
}
