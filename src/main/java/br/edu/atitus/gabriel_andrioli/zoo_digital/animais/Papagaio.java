package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Voador;

public class Papagaio extends Ave implements Voador {
    public Papagaio(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Olá!"); }
    @Override public void comer() { System.out.println(getNome() + " está comendo sementes."); }
    @Override public void voar() { System.out.println(getNome() + " está voando de galho em galho."); }
}
