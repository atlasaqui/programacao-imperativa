import java.util.Scanner;

public class Questao08 {
    public static long somarInteiros(int n) {
        if (n == 0) {
            return 0;
        }

        return n + somarInteiros(n - 1);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n = leitor.nextInt();

        if (n < 0) {
            System.out.println("Valor invalido.");
        } else {
            System.out.println(somarInteiros(n));
        }

        leitor.close();
    }
}
