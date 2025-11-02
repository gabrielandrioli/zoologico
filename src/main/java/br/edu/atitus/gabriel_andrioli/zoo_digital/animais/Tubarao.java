package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Tubarao extends Peixe implements Nadador, Predador {
    public Tubarao(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " está silencioso, mas imponente."); }
    @Override public void comer() { System.out.println(getNome() + " está se alimentando de peixes menores."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando velozmente nas profundezas."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando presas na água."); }
}
