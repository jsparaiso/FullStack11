
/*
EX17 – Decompor Número
Faça um Programa que leia um número inteiro menor que 1000 e imprima a quantidade de 
centenas, dezenas e unidades do mesmo. Observando os termos no plural a colocação do "e", da 
vírgula entre outros. Exemplo:
326 = 3 centenas, 2 dezenas e 6 unidades
12 = 1 dezena e 2 unidades.
Testar com: 326, 300, 100, 320, 310,305, 301, 101, 311, 111, 25, 20, 10, 21, 11, 1, 7 e 16 
 */
import java.util.Scanner;

public class C_Ex17DecomporNumero {
    public static void main(String[] arg) {
        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        // int milhares = 0;
        int centenas = 0;
        int dezenas = 0;
        int unidades = 0;
        //String textoMensagem = " ";
        System.out.print("informe um número inteiro menor que 100 : ");
        numero = scanner.nextInt();
        if (numero < 0 || numero >= 1000) {
            System.out.print("Número inválido.");
        } else {
           // milhares = numero / 1000;
           // centenas = (numero % 1000) / 100;
            centenas = numero / 100;
            dezenas = (numero % 100) / 10;
            unidades = numero % 10;
           // textoMensagem = "Ao decompor o número " + numero + " teremos ";
           // if (milhares > 0) {
           //      textoMensagem = textoMensagem + " milhares ";
           // }else {
           //      textoMensagem = textoMensagem + milhares + " milhar ";
           // }
           // System.out.printf("Ao decompor o número %d, teremos %d milhares, %d centenas, %d dezenas e %d unidades.%n", numero, milhares,
           //         centenas, dezenas, unidades);
            if (centenas > 0){
                System.out.println(centenas + (centenas > 1 ? " centenas" : " centena"));
            }
            if (dezenas > 0){
                if (unidades > 0) {
                    System.out.println(", ");
            }else{
                System.out.println("e ");
                 }
                System.out.println (dezenas + (dezenas > 1 ? " dezenas " : " dezena"));
            }    
            if (unidades> 0){
                if (centenas > 0 || dezenas > 0){
                   System.out.println("e ");
                }
            System.out.println(unidades + (unidades > 1 ? " unidades" : " unidade"));
            }
        }
        scanner.close();
    }
} 

