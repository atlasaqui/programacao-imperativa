import java.util.Scanner;

public class Questao04 {
    public static long fatorial(int n) {
        if (n == 0) {
            return 1;
        }

        return n * fatorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Valor invalido.");
        } else {
            System.out.println(fatorial(n));
        }

        leitor.close();
    }
}
