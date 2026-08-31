import java.util.Scanner;

public class AnaliseNumeros {
    static final int TOTAL_NUMEROS = 10;

    public static int encontrarMaiorNumero(int[] numeros) {
        int maiorNumero = numeros[0];
        for (int indiceNumero = 1; indiceNumero < numeros.length; indiceNumero++) {
            if (numeros[indiceNumero] > maiorNumero) {
                maiorNumero = numeros[indiceNumero];
            }
        }
        return maiorNumero;
    }

    public static int encontrarMenorNumero(int[] numeros) {
        int menorNumero = numeros[0];
        for (int indiceNumero = 1; indiceNumero < numeros.length; indiceNumero++) {
            if (numeros[indiceNumero] < menorNumero) {
                menorNumero = numeros[indiceNumero];
            }
        }
        return menorNumero;
    }

    public static int contarNumerosPares(int[] numeros) {
        int quantidadePares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                quantidadePares++;
            }
        }
        return quantidadePares;
    }

    public static double calcularMedia(int[] numeros) {
        int somaNumeros = 0;
        for (int numero : numeros) {
            somaNumeros += numero;
        }
        return (double) somaNumeros / numeros.length;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = new int[TOTAL_NUMEROS];

        for (int indiceNumero = 0; indiceNumero < TOTAL_NUMEROS; indiceNumero++) {
            numeros[indiceNumero] = leitor.nextInt();
        }

        System.out.println("Maior número: " + encontrarMaiorNumero(numeros));
        System.out.println("Menor número: " + encontrarMenorNumero(numeros));
        System.out.println("Quantidade de pares: " + contarNumerosPares(numeros));
        System.out.println("Média: " + calcularMedia(numeros));

        leitor.close();
    }
}