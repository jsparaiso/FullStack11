/*
Faça um Programa que peça o raio de um círculo, calcule e mostre sua área.
Á𝐫𝐞𝐚 = 𝛑𝐫2
 */
import java.util.Scanner;
public class Ex07AreaCirculo {
   public static void main (String [] args){
    Scanner scanner = new Scanner (System.in);
    System.out.print ("Informe o raio do círculo ");
    double raioCirculo = scanner.nextDouble();
    double areaCirculo =  Math.PI * Math.pow(raioCirculo, 2);
    System.out.printf("A área do círculo de raio %.2f é %.2f " , raioCirculo, areaCirculo);
    //System.out.printf("O valor reajustado do curso %s é : R$%.2f%n", nomeCurso, valorReajustado);
    scanner.close();

   } 
}
