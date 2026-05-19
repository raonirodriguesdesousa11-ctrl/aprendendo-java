package br.com.raoni.colecaoDeDados;

public class PessoaMorta extends Pessoa {
    private int anoDaMorte;

    public PessoaMorta(String name, int age, int anoDaMorte) {
        super(name, age);
        this.anoDaMorte = anoDaMorte;
    }

    public int getAnoDaMorte() {
        return anoDaMorte;
    }

    @Override
    public String toString() {
        return "nome: " + getName() +  " (morreu em: " + getAnoDaMorte() + ", aos "+ getAge() + " anos)";
    }
}
