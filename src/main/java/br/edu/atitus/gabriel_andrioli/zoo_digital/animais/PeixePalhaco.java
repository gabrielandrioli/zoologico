package br.edu.atitus.gabriel_andrioli.zoo_digital.animais;

import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.Nadador;

public class PeixePalhaco extends Peixe implements Nadador {
    public PeixePalhaco(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println(getNome() + " faz bolhas felizes."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo pequenos crustáceos."); }
    @Override public void nadar() { System.out.println(getNome() + " nada entre as anêmonas."); }
}
