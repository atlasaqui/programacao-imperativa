import java.util.Scanner;

public class SistemaNotasTurma {
    public static double calcularMediaAluno(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3;
    }

    public static String determinarSituacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    public static double calcularMediaGeralTurma(double[] mediasAlunos) {
        double somaMedias = 0;
        for (double media : mediasAlunos) {
            somaMedias += media;
        }
        return somaMedias / mediasAlunos.length;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int quantidadeAlunos = leitor.nextInt();
        double[] mediasAlunos = new double[quantidadeAlunos];

        for (int indiceAluno = 0; indiceAluno < quantidadeAlunos; indiceAluno++) {
            double nota1 = leitor.nextDouble();
            double nota2 = leitor.nextDouble();
            double nota3 = leitor.nextDouble();

            double mediaAluno = calcularMediaAluno(nota1, nota2, nota3);
            mediasAlunos[indiceAluno] = mediaAluno;

            System.out.printf("Aluno %d - Média: %.1f - %s%n",
                    indiceAluno + 1, mediaAluno, determinarSituacao(mediaAluno));
        }

        System.out.printf("Média geral da turma: %.1f%n", calcularMediaGeralTurma(mediasAlunos));
        leitor.close();
    }
}