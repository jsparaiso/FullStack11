
/*
Operação Frase: Faça um programa que receba uma frase qualquer informada via 
teclado e escreva no vídeo o que se segue:
A. Os primeiros 5(cinco) caracteres da frase;
B. Os últimos 5(cinco) caracteres da frase;
C. A quantidade de caracteres contidos na frase;
*/
import java.util.Scanner;

public class ExemploOperacaoFrase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tamanho;
        String frase;
        do 
        {
            System.out.println("Informe uma frase !");
            frase = scanner.nextLine();
            tamanho = frase.length();
            if (tamanho < 5){
                System.out.println ("A frase deve conter pelo menos 5 caracteres !");
                System.out.println ("Você digitou apenas " + tamanho + " caracteres !");
            } 
        }while (tamanho < 5);         
       
        String cincoPrim = frase.substring(0, 5);
        String cincoUlt = frase.substring(tamanho - 5, tamanho);
        System.out.println("A frase digitada foi : " + frase);
        System.out.println("A frase contém : " + tamanho + " caracteres");
        System.out.println("Primeiros 5 caracteres : " + cincoPrim);
        System.out.println("Últimos 5 caracteres : " + cincoUlt);
        scanner.close();
    }
}
