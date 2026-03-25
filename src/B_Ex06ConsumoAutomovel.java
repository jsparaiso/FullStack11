/*
Elabore um programa que calcule o consumo médio de um automóvel sendo 
fornecidos a distância total percorrida (em Km) e o total de combustível 
gasto (em litros), ambos, por intermédio do teclado. Sabe-se que o consumo 
médio de um automóvel é obtido pela razão entre a distância total 
percorrida e o total de combustível gasto no percurso. Portanto, apresente 
após o recebimento o valor que do consumo médio do automóvel, seguido 
da mensagem "km/l".
*/
import java.util.Scanner;

public class B_Ex06ConsumoAutomovel {
    public static void main(String [] args){
        try (Scanner scanner = new Scanner (System.in)){  
            System.out.print("Informe a Distância Total Percorrida em Km : ");
            double distanciaTotalPercorrida = scanner.nextDouble();
            System.out.print("Informe o Total de Combustível Gasto em Litros : ");
            double totalCombustivelGasto = scanner.nextDouble();
            double consumoMedioAutomovel = distanciaTotalPercorrida / totalCombustivelGasto;
            String valorFormatado = String.format("%.3f", consumoMedioAutomovel);
          //  double valor_arredondado = format(valorFormatado, ".2f");
            System.out.println("O Consumo Médio do Automóvel é : " + valorFormatado + " km/l");  
           // System.out.println("O Consumo Médio do Automóvel é : " + valor_arredondado + " km/l");         
        }

    }
    
}
