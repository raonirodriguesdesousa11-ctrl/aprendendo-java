package br.com.raoni.colecaoDeDados;

import java.util.ArrayList;
import br.com.raoni.colecaoDeDados.Pessoa;

public class Main {
   public static void main(String[] args) {

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa joao = new Pessoa();
        Pessoa maria = new Pessoa();
        Pessoa pedro = new Pessoa();

        pedro.setName("Pedro");
        maria.setName("Maria");
        joao.setName("João");

        pedro.setAge(12);
        maria.setAge(33);
        joao.setAge(344);

        listaDePessoas.add(pedro);
        listaDePessoas.add(maria);
        listaDePessoas.add(joao);

        System.out.println(listaDePessoas);
        System.out.println(listaDePessoas.size());
        System.out.println(listaDePessoas.get(0));


    }
}
