/*
Faça um Programa que pergunte em que turno você estuda. Peça para digitar M - Matutino ou V -
Vespertino ou N - Noturno. Imprima a mensagem "Bom Dia!", "Boa Tarde!" ou "Boa Noite!" ou "Valor 
Inválido!", conforme o caso.
 */

import java.util.Scanner;

public class C_Ex09Saudacao {
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Em que turno você estuda? M - Matutino, V - Vespertino, N - Noturno: ");
        char turno = scanner.next().toUpperCase().charAt(0);
        String saudacao = "";
        switch (turno) {
            case 'M':
                saudacao = "Bom Dia!";
                break;
            case 'V':
                saudacao = "Boa Tarde!";
                break;
            case 'N':
                saudacao = "Boa Noite!";
                break;
            default:
                saudacao = "Turno Inválido!";
        } 
        System.out.println(saudacao);
        scanner.close();
    }
    
}
