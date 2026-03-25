/*
Faça um programa que faça 5 perguntas para uma pessoa sobre um crime. As perguntas são:
a) "Telefonou para a vítima?"
b) "Esteve no local do crime?"
c) "Mora perto da vítima?"
d) "Devia para a vítima?"
e) "Já trabalhou com a vítima?"
O programa deve no final emitir uma classificação sobre a participação da pessoa no crime. Se a
pessoa responder positivamente a 2 questões ela deve ser classificada como "Suspeita", entre 3 e 4 
como "Cúmplice" e 5 como "Assassino". Caso contrário, ele será classificado como "Inocente".
 */
import java.util.Scanner;
public class C_Ex23Detetive {
    
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("Programa de investigação criminal, Responda as seguintes perguntas: ");
        System.out.print("1 - Telefonou para a vítima? ");
        char resposta1 = scanner.next().toUpperCase().charAt(0);
        int contadorSim = 0;
        String classificacao ="";
        if (resposta1 == 'S') {
            contadorSim++;
        }
        System.out.print("2 - Esteve no local do crime?");
        char resposta2 = scanner.next().toUpperCase().charAt(0);  
            if (resposta2 == 'S') {
                contadorSim++;
        }  
        System.out.print("3 - Mora perto da vítima?");
        char resposta3 = scanner.next().toUpperCase().charAt(0);
            if (resposta3 == 'S') {
                contadorSim++;
        }
        System.out.print("4 - Devia para a vítima?");
        char resposta4 = scanner.next().toUpperCase().charAt(0);
            if (resposta4 == 'S') {
                contadorSim++;
        }
        System.out.print("5 - Já trabalhou com a vítima?");
        char resposta5 = scanner.next().toUpperCase().charAt(0);
            if (resposta5 == 'S') {
             contadorSim++;
        }
        
        switch (contadorSim) {
            case 2:
                classificacao = "Suspeita";
                break;
            case 3:
                classificacao = "Cúmplice";
                break;  
            case 4:
                classificacao = "Cúmplice";
                break;
            case 5:
                classificacao = "Assassino";
                break;
            default:
                classificacao = "Inocente";
                break;
        }
        System.out.print("Classificação: " + classificacao);
        scanner.close();

    }
}
