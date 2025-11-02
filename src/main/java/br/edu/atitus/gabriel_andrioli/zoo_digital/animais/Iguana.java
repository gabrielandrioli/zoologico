package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Corredor;

public class Iguana extends Reptil implements Corredor {
    public Iguana(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " faz pequenos ruídos."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo folhas e frutos."); }
    @Override public void correr() { System.out.println(getNome() + " se desloca agilmente entre galhos e rochas."); }
}
