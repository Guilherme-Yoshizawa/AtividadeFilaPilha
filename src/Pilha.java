import java.util.ArrayList;
import java.util.Scanner;

public class Pilha {

    private ArrayList<String> pilha;

    public Pilha() {
        pilha = new ArrayList<>();
    }

    public void adicionar(String nome) {
        pilha.add(nome);
        System.out.println(nome + " entrou na pilha");
    }

    public void remover() {
        if (pilha.size() == 0) {
            System.out.println("Pilha está vazia!");
        } else {
            String pessoa = pilha.remove(pilha.size() - 1);
            System.out.println(pessoa + " saiu da pilha");
        }
    }

    public int contar() {
        return pilha.size();
    }

    public void mostrarPilha() {
        if (pilha.size() == 0) {
            System.out.println("Pilha vazia");
        } else {
            System.out.println("Pilha: " + pilha);
        }
    }

    public static void main(String[] args) {

        Pilha minhaPilha = new Pilha();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nSISTEMA DE PILHA");
            System.out.println("1 - Adicionar pessoa");
            System.out.println("2 - Remover pessoa");
            System.out.println("3 - Mostrar pilha");
            System.out.println("4 - Contar pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome da pessoa: ");
                    String nome = scanner.nextLine();
                    minhaPilha.adicionar(nome);
                    break;

                case 2:
                    minhaPilha.remover();
                    break;

                case 3:
                    minhaPilha.mostrarPilha();
                    break;

                case 4:
                    System.out.println("Total de pessoas: " + minhaPilha.contar());
                    break;

                case 0:
                    System.out.println("Saindo do sistema");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}