import java.util.Scanner;
public class testeArray02 {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];
        int soma = 0;
        double media = 0;
        System.out.println("Digite 5 números inteiros: ");
        for (int i = 0; i < numeros.length; i++){
            System.out.print ("Número " + (i + 1) + " : ");
            numeros[i] = scanner.nextInt();
            soma = soma + numeros[i]; // soma += numeros[i]
        }
        media = (double) soma / numeros.length;
        System.out.println("Soma : " + soma);
        System.out.printf("Média : %.2f%n" , media);
        scanner.close();
    }
}
