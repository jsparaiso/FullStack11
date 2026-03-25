/*
Elementos Duplicados
Implemente um programa que  receba 10 números interios e os armazene em um array. 
O programa deve remover todos os elementos duplicados do array e exibir o array resultante,
sem duplicadatas.
*/
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;    
public class Ex09_Arrays {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        int [] numeros = new int [10];
        
        System.out.print("Informe 10 unúmeros inteitos !");
        for (int i = 0; i < numeros.length; i++){
            System.out.print ("Número " + (i + 1) + " º Número : ");           
            numeros [i] = scanner.nextInt();
        }
       
        System.out.println("Números informados");
        System.out.print(Arrays.toString(numeros));
        Arrays.sort(numeros);
        //for (int i = 1; i < 10; i++){
        //    if (numeros[i] != numeros[i - 1]){
        //        System.out.print (numeros [i] + " ");
        //    }
        //}
        for (int i = 0; i < 10; i++){  // esta com erro
            for (int j = i + 1; j < 10; j++){
                if (numeros[i] != numeros[j]){
                    System.out.print (numeros [i] + " ");
                }
            }
        }
        scanner.close();
    }
        
}
