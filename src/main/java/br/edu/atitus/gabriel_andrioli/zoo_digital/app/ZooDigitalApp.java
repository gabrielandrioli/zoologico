package br.edu.atitus.gabriel_andrioli.zoo_digital.app;

import java.util.*;
import br.edu.atitus.gabriel_andrioli.zoo_digital.animais.*;
import br.edu.atitus.gabriel_andrioli.zoo_digital.comportamentos.*;

public class ZooDigitalApp {

    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarExemplos();
        int opcao;
        do {
            mostrarMenu();
            opcao = lerInt();
            switch (opcao) {
                case 1 -> cadastrarAnimal();
                case 2 -> listarTodos();
                case 3 -> listarPorInterface(Corredor.class);
                case 4 -> listarPorInterface(Nadador.class);
                case 5 -> listarPorInterface(Voador.class);
                case 6 -> listarPorInterface(Predador.class);
                case 7 -> System.out.println("Total de animais: " + Animal.getContador());
                case 0 -> System.out.println("Saindo. Até mais!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void inicializarExemplos() {
        animais.add(new Cachorro("Rex", 4));
        animais.add(new Gato("Mia", 2));
        animais.add(new Elefante("Dumbo", 10));
        animais.add(new Pinguim("Pingo", 3));
        animais.add(new Papagaio("Loro", 5));
        animais.add(new Falcao("Astor", 6));
        animais.add(new Tubarao("Jaws", 8));
        animais.add(new PeixePalhaco("Nemo", 1));
        animais.add(new Jacare("Zezinho", 12));
        animais.add(new Cobra("Sly", 4));
        animais.add(new Tartaruga("Shelly", 50));
        animais.add(new Iguana("Iggy", 3));
    }

    private static void mostrarMenu() {
        System.out.println("\n===== ZOO DIGITAL =====");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos Animais");
        System.out.println("3. Listar Animais Corredores");
        System.out.println("4. Listar Animais Nadadores");
        System.out.println("5. Listar Animais Voadores");
        System.out.println("6. Listar Animais Predadores");
        System.out.println("7. Exibir Total de Animais");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    private static int lerInt() {
        try {
            int v = Integer.parseInt(sc.nextLine().trim());
            return v;
        } catch (Exception e) {
            return -1;
        }
    }

    private static void cadastrarAnimal() {
        System.out.print("Digite o tipo (cachorro, gato, elefante, pinguim, papagaio, falcao, tubarao, peixepalhaco, jacare, cobra, tartaruga, iguana): ");
        String tipo = sc.nextLine().trim().toLowerCase();
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        System.out.print("Idade: ");
        int idade = lerInt();

        Animal novo = switch (tipo) {
            case "cachorro" -> new Cachorro(nome, idade);
            case "gato" -> new Gato(nome, idade);
            case "elefante" -> new Elefante(nome, idade);
            case "pinguim" -> new Pinguim(nome, idade);
            case "papagaio" -> new Papagaio(nome, idade);
            case "falcao" -> new Falcao(nome, idade);
            case "tubarao" -> new Tubarao(nome, idade);
            case "peixepalhaco", "peixe_palhaco", "peixe palhaco" -> new PeixePalhaco(nome, idade);
            case "jacare" -> new Jacare(nome, idade);
            case "cobra" -> new Cobra(nome, idade);
            case "tartaruga" -> new Tartaruga(nome, idade);
            case "iguana" -> new Iguana(nome, idade);
            default -> null;
        };

        if (novo != null) {
            animais.add(novo);
            System.out.println("Animal cadastrado com sucesso: " + novo.getNome() + " (" + novo.getClass().getSimpleName() + ")");
        } else {
            System.out.println("Tipo de animal não reconhecido.");
        }
    }

    private static void listarTodos() {
        System.out.println("\n--- Lista de Animais ---");
        for (Animal a : animais) {
            System.out.println(a.getNome() + " | Idade: " + a.getIdade() + " | Espécie: " + a.getClass().getSimpleName());
            a.emitirSom();
            a.comer();
            System.out.println();
        }
    }

    private static void listarPorInterface(Class<?> iface) {
        System.out.println("\n--- Animais que implementam: " + iface.getSimpleName() + " ---");
        for (Animal a : animais) {
            if (iface.isInstance(a)) {
                System.out.println(a.getNome() + " | " + a.getClass().getSimpleName());
                if (a instanceof Corredor c) c.correr();
                if (a instanceof Nadador n) n.nadar();
                if (a instanceof Voador v) v.voar();
                if (a instanceof Predador p) p.cacar();
                System.out.println();
            }
        }
    }
}
