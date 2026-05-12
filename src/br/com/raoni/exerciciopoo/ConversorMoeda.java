package br.com.raoni.exerciciopoo;

public class ConversorMoeda implements ConversaoFinanceira {

    @Override
    public double converterDolarParaReal(double dollar) {
        return dollar * 4.91;
    }

}
