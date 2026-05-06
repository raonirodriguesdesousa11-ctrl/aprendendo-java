import java.util.Random;
import java.util.Scanner;

public class AprenderMais {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int randomNumber = new Random().nextInt(100);
        int adivinharNumero = 0;
        int tentativas = 0;

        while(tentativas < 5){
            System.out.print("Digite um número entre 0 e 100: ");
            adivinharNumero = scanner.nextInt();
            tentativas++;

            if (adivinharNumero == randomNumber){
                System.out.println("adivinhou o número");
                break;
            } else if (adivinharNumero < randomNumber) {
                System.out.println("o número aleatório é maior que o digitado");
            }else {
                System.out.println("o número aleatório é menor que o digitado");
            }
        }
            if (tentativas == 5 && adivinharNumero != randomNumber){
               System.out.println("você errou em todas as tentativas, o número era: " + randomNumber);
            }


    }
}
