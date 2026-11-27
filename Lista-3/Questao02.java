import java.util.Locale;
import java.util.Scanner;

public class Questao02 {
    public static void ordenarPrecos(double[] precos) {
        for (int i = 0; i < precos.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < precos.length; j++) {
                if (precos[j] < precos[menor]) {
                    menor = j;
                }
            }

            double auxiliar = precos[i];
            precos[i] = precos[menor];
            precos[menor] = auxiliar;
        }
    }

    public static void mostrarPrecos(double[] precos, int secao) {
        System.out.print("Precos ordenados da secao " + secao + ":");
        for (double preco : precos) {
            System.out.printf(Locale.US, " %.2f", preco);
        }
        System.out.println();
        System.out.printf(Locale.US, "Preco mais barato da secao %d: %.2f%n", secao, precos[0]);
        System.out.printf(Locale.US, "Preco mais caro da secao %d: %.2f%n", secao, precos[precos.length - 1]);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US);
        int secoes = leitor.nextInt();

        for (int secao = 1; secao <= secoes; secao++) {
            int quantidade = leitor.nextInt();
            double[] precos = new double[quantidade];

            for (int i = 0; i < quantidade; i++) {
                precos[i] = leitor.nextDouble();
            }

            ordenarPrecos(precos);
            mostrarPrecos(precos, secao);
        }

        leitor.close();
    }
}
