import java.util.Scanner;

public class Questao06 {
    public static int potencia(int x, int n) {
        if (n == 0) {
            return 1;
        }

        return x * potencia(x, n - 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int x = leitor.nextInt();
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Expoente invalido.");
        } else {
            System.out.println(potencia(x, n));
        }

        leitor.close();
    }
}
