import java.util.Scanner;

public class Questao12 {
    public static long pell(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return 2 * pell(n - 1) + pell(n - 2);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Valor invalido.");
        } else {
            System.out.println(pell(n));
        }

        leitor.close();
    }
}
