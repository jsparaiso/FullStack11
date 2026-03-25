/*
A Treina Recife decorrente dos recentes aumentos de custos operacionais irá 
promover um aumento de 7.5% nos seus cursos de curta duração. Portanto, 
elabore um programa para receber via teclado o nome do curso e o valor 
atual em reais praticado. Ao final calcule e exiba o nome do curso e o novo 
valor com o aumento.
Para calcular o valor reajustado utilize esta expressão:
𝑽𝒂𝒍𝒐𝒓𝑹𝒆𝒂𝒋𝒖𝒔𝒕𝒂𝒅𝒐 = 𝑽𝒂𝒍𝒐𝒓𝑨𝒕𝒖𝒂𝒍 + (𝑽𝒂𝒍𝒐𝒓𝑨𝒕𝒖𝒂𝒍 ∗ 𝒑𝒆𝒓𝒄𝑫𝒆𝑹𝒆𝒂𝒋𝒖𝒔𝒕𝒆 𝟏𝟎𝟎 )
 */
import java.util.Scanner;

public class B_Ex04ReajustePrecos {
    public static final double percReajuste = 7.5;
    public static void main(String[] args) {
       
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Informe o Nome do Curso : ");
            String nomeCurso = scanner.nextLine(); 
            System.out.print("Informe o Valor Atual do Curso : R$ ");
            double valorAtualCurso = scanner.nextDouble();
            double valorReajustado = valorAtualCurso + ((valorAtualCurso * percReajuste) / 100);
           // System.out.println("O Curso " + nomeCurso + " teve o valor reajustado para : " + valorReajustado);
          // System.out.printf("o valor atual do curso %s : ", nomeCurso);
           System.out.printf("O valor reajustado do curso %s é : R$%.2f%n", nomeCurso, valorReajustado);
          // System.out.printf("O Curso " + nomeCurso + " teve o valor reajustado para R$%.2f%n", valorReajustado);
          //  System.out.printf("Valor Antigo  R$%.2f%n", valorAtualCurso);

        }
    }
    
}
