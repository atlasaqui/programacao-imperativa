import java.util.Scanner;

public class Questao03 {
    public static void ordenarAvaliacoes(int[] avaliacoes) {
        for (int i = 0; i < avaliacoes.length - 1; i++) {
            for (int j = 0; j < avaliacoes.length - 1 - i; j++) {
                if (avaliacoes[j] < avaliacoes[j + 1]) {
                    int auxiliar = avaliacoes[j];
                    avaliacoes[j] = avaliacoes[j + 1];
                    avaliacoes[j + 1] = auxiliar;
                }
            }
        }
    }

    public static void mostrarAvaliacoes(int[] avaliacoes) {
        System.out.print("Avaliacoes ordenadas:");
        for (int avaliacao : avaliacoes) {
            System.out.print(" " + avaliacao);
        }
        System.out.println();
        System.out.println("Melhor avaliacao: " + avaliacoes[0]);
        System.out.println("Pior avaliacao: " + avaliacoes[avaliacoes.length - 1]);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int quantidade = leitor.nextInt();
        int[] avaliacoes = new int[quantidade];

        for (int i = 0; i < quantidade; i++) {
            avaliacoes[i] = leitor.nextInt();
        }

        ordenarAvaliacoes(avaliacoes);
        mostrarAvaliacoes(avaliacoes);
        leitor.close();
    }
}
