import java.util.Scanner;

public class CalculoAzulejos {
    public static int calcularQuantidadeAzulejos(double alturaParede, double larguraParede,
                                                   double alturaAzulejo, double larguraAzulejo) {
        double areaParede = alturaParede * larguraParede;
        double areaAzulejo = alturaAzulejo * larguraAzulejo;
        double quantidadeExata = areaParede / areaAzulejo;
        return (int) Math.ceil(quantidadeExata);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double alturaParede = leitor.nextDouble();
        double larguraParede = leitor.nextDouble();
        double alturaAzulejo = leitor.nextDouble();
        double larguraAzulejo = leitor.nextDouble();

        int quantidadeAzulejos = calcularQuantidadeAzulejos(alturaParede, larguraParede, alturaAzulejo, larguraAzulejo);
        System.out.println("Quantidade de azulejos necessários: " + quantidadeAzulejos);

        leitor.close();
    }
}