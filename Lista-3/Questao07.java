import java.util.Scanner;

public class Questao07 {
    public static boolean ehPrimo(int n, int divisor) {
        if (n < 2) {
            return false;
        }

        if (divisor > n / divisor) {
            return true;
        }

        if (n % divisor == 0) {
            return false;
        }

        return ehPrimo(n, divisor + 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();
        System.out.println(ehPrimo(n, 2));
        leitor.close();
    }
}
