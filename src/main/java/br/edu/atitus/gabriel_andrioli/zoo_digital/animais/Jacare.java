package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Jacare extends Reptil implements Nadador, Predador {
    public Jacare(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " emite um rugido grave."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo uma presa fresca."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando sorrateiro no rio."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando na margem."); }
}
