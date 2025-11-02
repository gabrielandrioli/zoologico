package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Predador;

public class Cachorro extends Mamifero implements Corredor, Predador {
    public Cachorro(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " diz: Au au!"); }
    @Override public void comer() { System.out.println(getNome() + " está comendo ração."); }
    @Override public void correr() { System.out.println(getNome() + " está correndo pelo pátio!"); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando a meia que roubou."); }
}
