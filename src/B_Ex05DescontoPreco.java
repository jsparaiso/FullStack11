/*
A Treina Recife resolveu dar um desconto de 4.5% em todos os produtos 
comercializados em sua lojinha. Portanto, elabore um programa para receber 
via teclado o nome do produto e o valor atual em reais. Ao final calcule e 
exiba o nome do produto e o novo valor com o desconto aplicado.
Para calcular o valor com desconto utilize a expressão abaixo:
𝑽𝒂𝒍𝒐𝒓_𝑪𝒐𝒎𝑫𝒆𝒔𝒄𝒐𝒏𝒕𝒐 = 𝑽𝒂𝒍𝒐𝒓𝑨𝒕𝒖𝒂𝒍 − (𝑽𝒂𝒍𝒐𝒓𝑨𝒕𝒖𝒂𝒍 ∗ 𝒑𝒆𝒓𝒄𝑫𝒆𝑫𝒆𝒔𝒄𝒐𝒏𝒕𝒐 / 𝟏𝟎𝟎 )
*/

import java.util.Scanner;   
public class B_Ex05DescontoPreco {
    public static final double percDeDesconto = 4.5;
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Informe o Nome do Produto : ");
            String nomeProduto = scanner.nextLine(); 
            System.out.print("Informe o Valor Atual do Produto : ");
            double valorAtualProduto = scanner.nextDouble();
            double valorComDesconto = valorAtualProduto - ((valorAtualProduto * percDeDesconto) / 100);
            System.out.println("O Produto : " + nomeProduto + " teve o valor com desconto para : " + valorComDesconto);
        
        }
    }
    
}
