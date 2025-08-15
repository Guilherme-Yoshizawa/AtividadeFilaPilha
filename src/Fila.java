import java.util.ArrayList;
import java.util.Scanner;

public class Fila {

    private ArrayList<String> fila;

    public Fila() {
        fila = new ArrayList<>();
    }

    public void adicionar(String nome) {
        fila.add(nome);
        System.out.println(nome + " entrou na fila");
    }

    public void remover() {
        if (fila.size() == 0) {
            System.out.println("Fila está vazia!");
        } else {
            String pessoa = fila.remove(0);
            System.out.println(pessoa + " saiu da fila");
        }
    }

    public int contar() {
        return fila.size();
    }

    public void mostrarFila() {
        if (fila.size() == 0) {
            System.out.println("Fila vazia");
        } else {
            System.out.println("Fila: " + fila);
        }
    }

    public static void main(String[] args) {

        Fila minhaFila = new Fila();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nSISTEMA DE FILA");
            System.out.println("1 - Adicionar pessoa");
            System.out.println("2 - Remover pessoa");
            System.out.println("3 - Mostrar fila");
            System.out.println("4 - Contar pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome da pessoa: ");
                    String nome = scanner.nextLine();
                    minhaFila.adicionar(nome);
                    break;

                case 2:
                    minhaFila.remover();
                    break;

                case 3:
                    minhaFila.mostrarFila();
                    break;

                case 4:
                    System.out.println("Total de pessoas: " + minhaFila.contar());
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