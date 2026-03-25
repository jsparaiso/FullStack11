import java.util.Scanner;

public class testeSwitch {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe o mês de 1 a 12: ");
        int mes = scanner.nextInt();
        String extenso = "";
       
        switch (mes) {
            case 1:
                extenso = "Janeiro";
                break;
            case 2:
                extenso = "Fevereiro";
                break;
            case 3:
                extenso = "Março";
                break;
            case 4:
                extenso = "Abril";
                break;
            case 5:
                extenso = "Maio";
                break;
            case 6:
                extenso = "Junho";
                break;
            case 7:
                extenso = "Julho";
                break;
            case 8:
                extenso = "Agosto";
                break;
            case 9:
                extenso = "Setembro";
                break;
            case 10:
                extenso = "Outubro";
                break;
            case 11:
                extenso = "Novembro";
                break;
           // case 12:
           //     extenso = "Dezembro";
            //    break;
            default:
                extenso = "Mês inválido!";
        }
        System.out.print ("O por extenso é: " + extenso);
        scanner.close();
    }
}
