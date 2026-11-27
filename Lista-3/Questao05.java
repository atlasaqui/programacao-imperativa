import java.util.Scanner;

public class Questao05 {
    public static String decimalParaBinario(int n) {
        return decimalParaBinario((long) n);
    }

    public static String decimalParaBinario(long n) {
        if (n < 0) {
            return "-" + decimalParaBinario(-n);
        }

        if (n < 2) {
            return String.valueOf(n);
        }

        return decimalParaBinario(n / 2) + n % 2;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();
        System.out.println(decimalParaBinario(n));
        leitor.close();
    }
}
