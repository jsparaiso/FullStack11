import java.util.Scanner;

public class TesteIfElse {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Digite a idade do Funcionário : ");
    int idade = scanner.nextInt();
    System.out.print("Digite o sexo do Funcionário : (M/F): ");
    char sexo = scanner.next().toUpperCase().charAt(0);    
    System.out.print("Digite o salário do Funcionário : R$");
    double salario = scanner.nextDouble();
    double novoSalario = salario;
    double reajuste = 0.0;

    if (idade > 30) {
        if (sexo == 'M' && salario <= 3000.00) {  
           reajuste = 0.30;
        } else {
        if (sexo == 'F'){
            reajuste = 0.50;
         }
        }
           
    } else {
        if (sexo == 'F'){
            reajuste = 0.40;
        } 
        else 
            if (sexo == 'M'){
           reajuste = 0.20;
        }
    }
    if (reajuste > 0.0) {
        novoSalario = salario + (salario * reajuste);
        System.out.printf("O novo salário do Funcionário é : R$%.2f", novoSalario);
    } else {
        System.out.println("O Funcionário não terá reajuste salarial.");
    }
    
    scanner.close();
  }   
}
