/*
Faça um programa que receba do teclado dois valores do tipo real denominados nota1 e 
nota2, estes correspondem as notas que um aluno obteve no curso de lógica da Treina Recife. 
Após o recebimento calcule e exiba na tela a mensagem “A média Calculada foi:” acrescido 
da média aritmética calculada das notas recebidas.
 */
import java.util.Scanner;

public class Ex05MediaAritmetica {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) { // nao precisa do close
            System.out.print("Informe a 1ª Nota: ");
            double nota01 = scanner.nextDouble();
            System.out.print("Informe a 2ª Nota: ");
            double nota02 = scanner.nextDouble();
            double mediaAritmetica = (nota01 + nota02) / 2;
            System.out.println("A Média Aritmética das Notas informadas é: " + mediaAritmetica);
            //  scanner.close();  O scanner.close() é chamado automaticamente aqui, mesmo se uma exceção ocorrer 
    
        }
    }
}
