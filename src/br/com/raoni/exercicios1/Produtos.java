package br.com.raoni.exercicios1;

public class Produtos {
    int codigo1;
    int codigo2;
    double valor1;
    double valor2;
    int quantidade1;
    int quantidade2;

    double ipiSobreProdutos(int ipi) {
        if (ipi != 0) {
            double totalComIpi = (valor1 * quantidade1 + valor2 * quantidade2) * (ipi / 100 + 1);
            return totalComIpi;
        } else {
            return valor1 * quantidade1 + valor2 * quantidade2;
        }
    }
}
