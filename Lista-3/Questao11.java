import java.util.Scanner;

public class Questao11 {
    public static long tribonacci(int n) {
        if (n == 0 || n == 1) {
            return 0;
        }

        if (n == 2) {
            return 1;
        }

        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Valor invalido.");
        } else {
            System.out.println(tribonacci(n));
        }

        leitor.close();
    }
}
