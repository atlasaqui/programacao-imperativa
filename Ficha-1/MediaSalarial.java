import java.util.Scanner;

public class MediaSalarial {
    public static double calcularMediaSalarial(double[] salarios) {
        double somaSalarios = 0;
        for (double salario : salarios) {
            somaSalarios += salario;
        }
        return somaSalarios / salarios.length;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int quantidadeFuncionarios = leitor.nextInt();
        double[] salarios = new double[quantidadeFuncionarios];

        for (int indiceFuncionario = 0; indiceFuncionario < quantidadeFuncionarios; indiceFuncionario++) {
            salarios[indiceFuncionario] = leitor.nextDouble();
        }

        System.out.printf("Média salarial: %.2f%n", calcularMediaSalarial(salarios));
        leitor.close();
    }
}