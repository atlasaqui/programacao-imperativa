import java.util.Scanner;

public class Questao10 {
    public static int potencia(int x, int k) {
        if (k == 0) {
            return 1;
        }

        return x * potencia(x, k - 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int x = leitor.nextInt();
        int k = leitor.nextInt();

        if (k < 0) {
            System.out.println("Expoente invalido.");
        } else {
            System.out.println(potencia(x, k));
        }

        leitor.close();
    }
}
