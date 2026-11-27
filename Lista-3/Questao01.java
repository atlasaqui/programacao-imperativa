import java.util.Scanner;

public class Questao01 {
    public static void ordenarVendas(int[] vendas) {
        for (int i = 1; i < vendas.length; i++) {
            int venda = vendas[i];
            int j = i - 1;

            while (j >= 0 && vendas[j] > venda) {
                vendas[j + 1] = vendas[j];
                j--;
            }

            vendas[j + 1] = venda;
        }
    }

    public static double calcularMediana(int[] vendas) {
        int meio = vendas.length / 2;

        if (vendas.length % 2 == 0) {
            return ((double) vendas[meio - 1] + vendas[meio]) / 2;
        }

        return vendas[meio];
    }

    public static void mostrarVendas(int[] vendas, int produto) {
        System.out.print("Vendas ordenadas do produto " + produto + ":");
        for (int venda : vendas) {
            System.out.print(" " + venda);
        }
        System.out.println();
        System.out.println("Mediana das vendas do produto " + produto + ": " + calcularMediana(vendas));
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int produtos = leitor.nextInt();

        for (int produto = 1; produto <= produtos; produto++) {
            int quantidade = leitor.nextInt();
            int[] vendas = new int[quantidade];

            for (int i = 0; i < quantidade; i++) {
                vendas[i] = leitor.nextInt();
            }

            ordenarVendas(vendas);
            mostrarVendas(vendas, produto);
        }

        leitor.close();
    }
}
