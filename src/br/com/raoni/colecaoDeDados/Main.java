package br.com.raoni.colecaoDeDados;

import java.util.ArrayList;
import br.com.raoni.colecaoDeDados.Pessoa;

public class Main {
   public static void main(String[] args) {

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa joao = new Pessoa("joão", 12);
        Pessoa maria = new Pessoa("maria", 23);
        Pessoa pedro = new PessoaMorta("pedro", 78, 1999);

        listaDePessoas.add(pedro);
        listaDePessoas.add(maria);
        listaDePessoas.add(joao);

        System.out.println(listaDePessoas);
        System.out.println(listaDePessoas.size());
        System.out.println(listaDePessoas.get(0));


    }
}
