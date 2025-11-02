package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Pinguim extends Ave implements Nadador, Predador {
    public Pinguim(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Prrr!"); }
    @Override public void comer() { System.out.println(getNome() + " está comendo peixe."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando no gelo!"); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando Krill no gelo."); }
}
