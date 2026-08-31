import java.util.Scanner;

public class VolumeLataOleo {
    public static double calcularVolumeCilindro(double raio, double altura) {
        return Math.PI * Math.pow(raio, 2) * altura;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double raio = leitor.nextDouble();
        double altura = leitor.nextDouble();

        System.out.printf("Volume da lata de óleo: %.2f m³%n", calcularVolumeCilindro(raio, altura));
        leitor.close();
    }
}