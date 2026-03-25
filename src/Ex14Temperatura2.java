/*
Faça um Programa que peça a temperatura em graus Celsius, transforme e mostre em graus 
Fahrenheit.
 */
import java.util.Scanner;
public class Ex14Temperatura2 {
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("Informe a temperatura em graus Celsius :");
        double temperaturaCelsius = scanner.nextDouble();
        double temperaturaFahrenheit = (temperaturaCelsius * 9/5) + 32;
        System.out.printf("A temperatura de %.2f graus Celsius corresponde a %.2f graus Fahrenheit ", temperaturaCelsius, temperaturaFahrenheit);
        scanner.close();
        
    }

}
