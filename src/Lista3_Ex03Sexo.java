/*
Faça um programa que leia e valide as seguintes informações:
a) Nome: maior que 3 caracteres;
b) Idade: entre 0 e 150;
c) Salário: maior que zero;
d) Sexo: 'f' ou 'm';
e) Estado Civil: 's', 'c', 'v', 'd';
 */
import java.util.Scanner;
public class Lista3_Ex03Sexo {
    
    public static void main (String [] args){

        Scanner scanner = new Scanner (System.in);
        String nome;
        char sexo, estadoCivil;
        int idade;
        double salario;
        do {
            System.out.print("Informe o Nome  (mais de 3 caracteres :");
            nome = scanner.nextLine();
        } while (nome.length() <= 3);
        do {
            System.out.print("Informe o Idade (de 0 a 150):");
            idade = scanner.nextInt();
        } while (idade < 0 || idade > 150);
        do {
            System.out.print("Informe o Salário ( maior que zero):");
            salario  = scanner.nextDouble();
        } while (salario <= 0);
        do {
            System.out.print("Informe o sexo 'F' ou 'M'.");
            sexo = scanner.next().toUpperCase().charAt(0);
            if (sexo != 'M' && sexo != 'F'){
                System.out.println("Erro, Digite apenas 'F' ou 'M'.");
            }
        } while (sexo != 'M' && sexo != 'F'); 
        do {
            System.out.print("Informe o Estado Civil ('S', 'C', 'V', 'D'.");
            estadoCivil = scanner.next().toUpperCase().charAt(0);
            if (estadoCivil != 'S' && estadoCivil != 'C' && estadoCivil != 'V' && estadoCivil != 'D'){
                System.out.println("Erro, Digite apenas 'S', 'C', 'V', 'D'.");
            }
        } while (estadoCivil != 'S' && estadoCivil != 'C' && estadoCivil != 'V' && estadoCivil != 'D' ); 
        
        System.out.println("Nome : " + nome);
        System.out.println("Idade : " + idade);
        System.out.printf("Salário : R$ %.2f%n" ,salario);
        System.out.println("Sexo  : " + sexo);
        System.out.println("Estado Civil  : " + estadoCivil);
        scanner.close();
    }
    
}
