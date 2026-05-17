package br.com.raoni.exercicios1;

import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "Raoni Rodrigues de Sousa";
        double balance = 1000;
        String accountType = "corrente";
        byte choose = 0;
        String typeCurrency = "R$";

        String clientData = """
                *********************************************
                Dados iniciais do cliente:
                
                Nome:               %s
                Tipo de conta:      %s
                Saldo inicial:      %s %.2f
                
                *********************************************
                """;
        String clientDataResult = String.format(clientData, name, accountType, typeCurrency, balance);

        String operations = """
                Operações:
                
                1- consultar saldo
                2- Transferir valor
                3- Receber Valor
                4- Sair
                
                digite sua escolha:
                """;

        System.out.println(clientDataResult);

        while (choose != 4) {
            System.out.println(operations);
            choose = scanner.nextByte();

            if (choose == 1){
                System.out.println("seu saldo atual é: " + typeCurrency + " " + balance );
            } else if (choose == 2) {
                System.out.println("digite o valor que vai ser tranferido: ");
                double transfer = scanner.nextDouble();

                if (transfer > balance){
                    System.out.println("Saldo insuficiente para transferência.");
                } else {
                    balance -= transfer;
                    System.out.printf("""
                            transferência concluida!
                            seu saldo agora é de: %s %.2f
                            %n""", typeCurrency, balance);
                }
            } else if (choose == 3) {
                System.out.println("digite o valor que vai ser recebido: ");
                double receipt = scanner.nextDouble();
                balance += receipt;
                System.out.printf("""
                        Seu saldo foi atualizado!!!
                        Seu saldo agora é de: %s %.2f
                        """, typeCurrency, balance);
            } else if (choose == 4) {
                System.out.println("tchau!!!");
            }else {
                System.out.println("não existe escolha com esse número");
            }


        }

    }
}