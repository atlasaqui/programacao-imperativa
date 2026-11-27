import java.util.Scanner;

public class Questao09 {
    public static double somarInversos(int n) {
        if (n == 0) {
            return 0;
        }

        return 1.0 / n + somarInversos(n - 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Valor invalido.");
        } else {
            System.out.println(somarInversos(n));
        }

        leitor.close();
    }
}
