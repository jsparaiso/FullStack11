
/*
Faça um Programa para uma loja de tintas. O programa deverá pedir o tamanho em metros 
quadrados da área a ser pintada. Considere que a cobertura da tinta é de 1 litro para cada 6 metros 
quadrados e que a tinta é vendida em latas de 18 litros, que custam R$ 80,00 ou em galões de 3,6 
litros, que custam R$ 25,00.
Informe ao usuário as quantidades de tinta a serem compradas e os respectivos preços em 3 
situações:
a) comprar apenas latas de 18 litros;
b) comprar apenas galões de 3,6 litros;
c) misturar latas e galões, de forma que o desperdício de tinta seja 
menor. Acrescente 10% de folga e sempre arredonde os valores para 
cima, isto é, considere latas cheias. 
 */
import java.util.Scanner;

public class B_Ex20ConversãoTintas {
    public static void main(String[] args) {
        final double coberturaPorLitro = 6.0;
        final double capacidadeLata = 18.0;
        final double capacidadeGalao = 3.6;
        final double precoLata = 80.0;
        final double precoGalao = 25.0;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Informe a área em metros quadrados a ser pintada: ");
            double area = scanner.nextDouble();

            double litrosNecessarios = area / coberturaPorLitro;

            // a) Apenas latas de 18 litros
            // int latasNecessarias = (int) Math.ceil(litrosNecessarios / capacidadeLata);
            int latasNecessarias = (int) ((litrosNecessarios + 18) / capacidadeLata);
            double custoLatas = latasNecessarias * precoLata;

            // b) Apenas galões de 3,6 litros
            int galoesNecessarios = (int) Math.ceil(litrosNecessarios / capacidadeGalao);
            double custoGaloes = galoesNecessarios * precoGalao;

            // c) Mistura de latas e galões
            double coberturaComFOlga = litrosNecessarios * 1.10; // Acrescenta 10% de folga
            int latasMistas = (int) ((coberturaComFOlga + 18) / 18);
            int galoesMistos = 0;
            double resto = coberturaComFOlga % 18;

            if (resto > 0) {
                galoesMistos = (int) ((resto + 3.6) / 3.6);
            }
            double precoMisto = (latasMistas * 80.) + (galoesMistos * 25.0);

            // int latasMistura = (int) (litrosNecessarios / capacidadeLata);
            // double litrosRestantes = litrosNecessarios - (latasMistura * capacidadeLata);
            // int galoesMistura = (int) Math.ceil(litrosRestantes / capacidadeGalao);
            // double custoMistura = (latasMistura * precoLata) + (galoesMistura *
            // precoGalao);

            // Exibição dos resultados
            System.out.printf("Opção A - Apenas Latas: %d latas, Custo: R$ %.2f%n", latasNecessarias, custoLatas);
            System.out.printf("Opção B - Apenas Galões: %d galões, Custo: R$ %.2f%n", galoesNecessarios, custoGaloes);
            // System.out.printf("Opção C - Mistura: %d latas e %d galões, Custo: R$
            // %.2f%n", latasMistura, galoesMistura, custoMistura);
            System.out.printf("Opção C - Mistura: %d latas e %d galões, Custo: R$ %.2f%n", latasMistas, galoesMistos,
                    precoMisto);
            scanner.close();
        }
    }
}
