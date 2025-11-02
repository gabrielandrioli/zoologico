package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Voador;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Falcao extends Ave implements Voador, Predador {
    public Falcao(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Screech!"); }
    @Override public void comer() { System.out.println(getNome() + " está se alimentando de pequenas presas."); }
    @Override public void voar() { System.out.println(getNome() + " está planando alto no céu."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando roedores com precisão."); }
}
