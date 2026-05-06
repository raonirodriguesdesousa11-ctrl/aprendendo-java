import java.util.Scanner;

public class Execicios {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite um numero inteiro para descobrir se é par ou ímpar: ");
        int num1 = scanner.nextInt();

        String result;

        if (num1 % 2 == 0){
            result = "par";
        } else {
            result = "ímpar";
        }

        System.out.println("o número é: " + result);
        System.out.println("segundo exercício");

        System.out.println("agora escolha dois numeros para compara-los");

        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        if (num2 == num3){
            System.out.println("os números escolhidos são iguais");
        } else if (num2 > num3) {
            System.out.println("os numeros são diferentes e o número " + num2 + "é maior que o " + num3);
        }else {
            System.out.println("os numeros são diferentes e o número " + num3 + " é maior que o " + num2);
        }


    }
}