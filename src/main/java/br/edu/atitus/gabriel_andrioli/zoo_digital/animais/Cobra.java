package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Cobra extends Reptil implements Predador {
    public Cobra(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " sibila de forma ameaçadora."); }
    @Override public void comer() { System.out.println(getNome() + " está engolindo sua presa."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando roedores discretamente."); }
}
