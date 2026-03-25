/*
Faça um Programa que calcule a área de um quadrado, em seguida mostre o dobro desta 
área para o usuário.Á𝒓𝒆𝒂 = 𝑳𝒂𝒅𝒐2
*/
import java.util.Scanner;
public class Ex08DobroAreaQuadrado {
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("Informe a medida do Lado de um Quadrado :");
        double ladoQuadrado = scanner.nextDouble();
        double areaQuadrado = Math.pow(ladoQuadrado, 2);
        double dobroAreaQuadrado = areaQuadrado * 2;
        System.out.printf("A área do quadrado de lado %.2f é : %.2f ", ladoQuadrado, areaQuadrado);
        System.out.printf("O dobro da área do quadrado é : %.2f " , dobroAreaQuadrado);
        scanner.close();
    }

}
