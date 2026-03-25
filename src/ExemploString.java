/*
DD/MM/AAAA
*/

import java.util.Scanner;
public class ExemploString {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe a data no formato DD/MM/MAAAA: ");
        String data = scanner.nextLine();
        String dia = data.substring(0, 2);
        String mes = data.substring(3, 5);
        String ano = data.substring(6, 10);
        int diaInt = Integer.parseInt(dia);
        int mesInt = Integer.parseInt(mes);
        int anoInt = Integer.parseInt(ano);
        int soma = diaInt + mesInt + anoInt;
        System.out.println(soma);
        scanner.close();
    }
   

}
