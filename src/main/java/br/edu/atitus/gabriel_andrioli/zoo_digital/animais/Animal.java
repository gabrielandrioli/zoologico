package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

public abstract class Animal {
    private String nome;
    private int idade;
    protected static int contador = 0;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        contador++;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public static int getContador() { return contador; }

    public abstract void emitirSom();
    public abstract void comer();
}
