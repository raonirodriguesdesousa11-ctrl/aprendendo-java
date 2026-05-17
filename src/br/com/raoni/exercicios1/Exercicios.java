package br.com.raoni.exercicios1;

import java.util.Scanner;

public class Exercicios {
    public static void main(String[] args) {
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

        // esse é um execício do curso da alura

        //mostrar a idade de uma pessoa em dias
        System.out.println("digite seus anos de vida: ");
        int years = scanner.nextInt();
        System.out.println("digite seus meses de vida: ");
        int months = scanner.nextInt();
        System.out.println("digite o que sobra em dias: ");
        int days = scanner.nextInt();

        int ageInDay = (years * 365) + (months * 30) + days;

        System.out.println("Sua idade em dias é: " + ageInDay + " dias");

        // segundo exercício - media de 8,9 e 7, média de 4,5 e 6, tirar a média das médias.

        double media1 = (8 + 9 + 7) / 3;
        System.out.println("a média dos números 8, 9 e 7 é: " + media1);

        double media2 = (4 + 5 + 6) / 3;
        System.out.println("a média dos números 4, 5 e 6 é: " + media2);

        double mediaDasMedias = (media1 + media2) / 2;        
        System.out.println("a média dessas medias é: " + mediaDasMedias);

        // terceiro exercício - saldo com reajuste de 1%

        System.out.println("digite um saldo e reajustarei à 1%: ");
        double saldo1 = scanner.nextDouble();
        
        double saldoReajuste = saldo1 * 0.01 + saldo1;

        System.out.println("saldo com reajuste: " + saldoReajuste);

        //quarto exercício - IPI sobre produto.
        //para me ajudar a aprender POO, irei fazer esse exercício com orientado a objetos

        Produtos pecas = new Produtos();

        pecas.valor1 = 233.00;
        pecas.valor2 = 398.00;

        pecas.quantidade1 = 3;
        pecas.quantidade2 = 5;

        System.out.println("valor de produtos com IPI: " + pecas.ipiSobreProdutos(23));

        //quinto exercício - calcular quantos salários mínimos uma pessoa recebe com base no salário que ela informar

        System.out.println("digite o seu salário:");
        double salario = scanner.nextDouble();
        double salarioMinimo = 788.00;

        double quantidadeSalarioMinimo = salario / salarioMinimo;

        System.out.printf("Você ganha o equivalente a %.2f salários mínimos.%n", quantidadeSalarioMinimo);

        //sexto exercício (ultimo) - antecessor e sucessor de um número

        System.out.println("digite um número para descobrir seu antecessor e seu sucessor: ");
        int numero = scanner.nextInt();

        int numeroAntecessor = numero - 1;
        int numeroSucessor = numero + 1;

        System.out.printf("o antecessor do número %,d é %,d.%n", numero, numeroAntecessor);
        System.out.printf("o sucessor do número %,d é %,d.%n", numero, numeroSucessor);

        scanner.close();
    }
}