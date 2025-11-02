package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

public class Elefante extends Mamifero {
    public Elefante(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Trumpet! (barrito)"); }
    @Override public void comer() { System.out.println(getNome() + " está comendo folhas e frutas."); }
}
