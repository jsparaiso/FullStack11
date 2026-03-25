/*
Faça um Programa que peça a temperatura em graus Fahrenheit, transforme e mostre a 
temperatura em graus Celsius.𝑪 = 𝟓 ∗ ((𝑭 − 𝟑𝟐)/𝟗)
 */
import java.util.Scanner;
public class Ex13Temperatura1 {
    public static void main(String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("Informe a temperatura em graus Fahrenheit");
        double temperaturaFahrenheit = scanner.nextDouble();
        double temperaturaCelsius = 5 * ((temperaturaFahrenheit - 32) / 9);
        System.out.printf("A temperatura de %.2f graus Fahrenheit corresponde a %.2f ", temperaturaFahrenheit, temperaturaCelsius);
        scanner.close();    
        
    }
}
