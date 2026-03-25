/*
 */
import java.util.Scanner;
public class Lista3_Ex07_MaiorMenorNumero {
    public static void main (String [] args){
        int contador = 1;
        int numero = 0;
        int maior = 0;
        int menor = 0;
        //String nome ="abacate";
        //String teste = nome.substring(3);
        //System.out.println(nome + "     " + teste );
        
        Scanner scanner = new Scanner(System.in);
        while (contador <= 5){
            System.out.print("Informe o " + contador + "º número ");
            numero = scanner.nextInt();
            if (contador == 1){
                maior = numero;
                menor = numero;
            }
            
            if (numero > maior){
                maior = numero;
            }
            if (numero < menor){
                menor = numero;
            }
            contador+=1;
        }
        System.out.println("O maior Número digitado foi : " + maior);
        System.out.println("O menor Número digitado foi : " + menor);
        scanner.close();
    }
}
