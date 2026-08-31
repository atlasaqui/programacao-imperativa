import java.util.ArrayList;
import java.util.Scanner;

public class SistemaEstatisticasNumeros {
    static final int VALOR_SENTINELA = -1;

    public static int calcularSoma(ArrayList<Integer> numeros) {
        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        return soma;
    }

    public static double calcularMedia(ArrayList<Integer> numeros, int soma) {
        return (double) soma / numeros.size();
    }

    public static int encontrarMaiorNumero(ArrayList<Integer> numeros) {
        int maiorNumero = numeros.get(0);
        for (int numero : numeros) {
            if (numero > maiorNumero) {
                maiorNumero = numero;
            }
        }
        return maiorNumero;
    }

    public static int encontrarMenorNumero(ArrayList<Integer> numeros) {
        int menorNumero = numeros.get(0);
        for (int numero : numeros) {
            if (numero < menorNumero) {
                menorNumero = numero;
            }
        }
        return menorNumero;
    }

    public static int contarPares(ArrayList<Integer> numeros) {
        int quantidadePares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                quantidadePares++;
            }
        }
        return quantidadePares;
    }

    public static int contarImpares(ArrayList<Integer> numeros) {
        int quantidadeImpares = 0;
        for (int numero : numeros) {
            if (numero % 2 != 0) {
                quantidadeImpares++;
            }
        }
        return quantidadeImpares;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        int numeroLido = leitor.nextInt();
        while (numeroLido != VALOR_SENTINELA) {
            numeros.add(numeroLido);
            numeroLido = leitor.nextInt();
        }

        int soma = calcularSoma(numeros);

        System.out.println("Quantidade de números: " + numeros.size());
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + calcularMedia(numeros, soma));
        System.out.println("Maior número: " + encontrarMaiorNumero(numeros));
        System.out.println("Menor número: " + encontrarMenorNumero(numeros));
        System.out.println("Quantidade de pares: " + contarPares(numeros));
        System.out.println("Quantidade de ímpares: " + contarImpares(numeros));

        leitor.close();
    }
}