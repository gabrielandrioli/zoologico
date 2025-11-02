package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Gato extends Mamifero implements Corredor, Predador {
    public Gato(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Miau!"); }
    @Override public void comer() { System.out.println(getNome() + " está comendo ração e caçando uma bolinha."); }
    @Override public void correr() { System.out.println(getNome() + " faz uma corrida rápida atrás do brinquedo."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando um inseto no canto."); }
}
