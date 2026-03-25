/*
Faça um programa que leia um nome de usuário e a sua senha e não aceite a senha igual ao nome 
do usuário, mostrando uma mensagem de erro e voltando a pedir as informações.
 */
import java.util.Scanner;
public class Lista3_Ex02_LoginSenha {
    public static void main (String [] args){
        try (Scanner scanner = new Scanner(System.in)) {
            String login = " ";
            String senha = " ";

            do {
                System.out.print("Digite o Login : ");
                login = scanner.nextLine();
                System.out.print("Digite a Senha : ");
                senha = scanner.nextLine();
                if (login.equals(senha)) {
                    System.out.println("A senha não pode ser igual ao Login ! Tente Novamente.");
                }
            } while (login.equals(senha));

            System.out.println("Login : " + login + " Senha : " + senha + " Válidos"); 
            scanner.close();
        }
    }
}
