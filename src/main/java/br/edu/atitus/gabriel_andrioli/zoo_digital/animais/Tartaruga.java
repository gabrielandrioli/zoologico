package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Nadador;

public class Tartaruga extends Reptil implements Nadador {
    public Tartaruga(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " faz um som calmo enquanto se move."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo algas."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando lentamente."); }
}
