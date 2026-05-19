package br.com.raoni.colecaoDeDados;

public class Pessoa {
    private String name;
    private int age;

    public Pessoa(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName(){
        return name;
    }
    void setName(String name){
        this.name = name;
    }
    int getAge(){
        return age;
    }
    void setAge(int age){
        this.age = age;
    }

    @Override
    public String toString() {
        return "nome: " + getName() +  " (idade: " + getAge() + ")";
    }
}
