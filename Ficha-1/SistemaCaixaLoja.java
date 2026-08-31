import java.util.ArrayList;
import java.util.Scanner;

public class SistemaCaixaLoja {
    public static double calcularTotalCompra(ArrayList<Double> precos) {
        double totalCompra = 0;
        for (double preco : precos) {
            totalCompra += preco;
        }
        return totalCompra;
    }

    public static double calcularDesconto(double totalCompra) {
        if (totalCompra > 500) {
            return totalCompra * 0.15;
        } else if (totalCompra > 200) {
            return totalCompra * 0.10;
        } else {
            return 0;
        }
    }

    public static double calcularValorFinal(double totalCompra, double desconto) {
        return totalCompra - desconto;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Double> precosProdutos = new ArrayList<>();

        double precoProduto = leitor.nextDouble();
        while (precoProduto != 0) {
            precosProdutos.add(precoProduto);
            precoProduto = leitor.nextDouble();
        }

        double totalCompra = calcularTotalCompra(precosProdutos);
        double desconto = calcularDesconto(totalCompra);
        double valorFinal = calcularValorFinal(totalCompra, desconto);

        System.out.printf("Total da compra: %.2f%n", totalCompra);
        System.out.printf("Desconto: %.2f%n", desconto);
        System.out.printf("Valor final: %.2f%n", valorFinal);

        leitor.close();
    }
}