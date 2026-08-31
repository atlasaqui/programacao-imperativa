import java.util.Scanner;

public class PotenciaElevarMassa {
    static final double GRAVIDADE = 9.81;
    static final double FATOR_CONVERSAO_HP = 745.6999;

    public static double calcularPotenciaEmHp(double massa, double altura, double tempo) {
        double potenciaEmWatts = (massa * GRAVIDADE * altura) / tempo;
        return potenciaEmWatts / FATOR_CONVERSAO_HP;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double massa = leitor.nextDouble();
        double altura = leitor.nextDouble();
        double tempo = leitor.nextDouble();

        System.out.printf("Potência necessária: %.3f hp%n", calcularPotenciaEmHp(massa, altura, tempo));
        leitor.close();
    }
}