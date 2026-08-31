import java.util.Scanner;

public class CalculoFatorial {
    public static long calcularFatorial(int numero) {
        long resultado = 1;
        for (int fator = 2; fator <= numero; fator++) {
            resultado *= fator;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero = leitor.nextInt();

        System.out.println("Fatorial: " + calcularFatorial(numero));
        leitor.close();
    }
}