/*
Faça um Programa que converta metros para centímetros.
 */
import java.util.Scanner;
public class Ex06ConversaoNumeros {
  public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);
    System.out.println("Informe Numero em METROS a ser convertiudo para Centímetros");
    double numMetros = scanner.nextDouble();
    double numCentimetros = numMetros *  100;
    System.out.println(numMetros + " metros é igual a " + numCentimetros + " centímetros.");  
    scanner.close();  
  }
}

