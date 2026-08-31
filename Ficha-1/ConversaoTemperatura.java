import java.util.Scanner;
public class ConversaoTemperatura {

    public static double celsiusParaFahrenheit(double temperaturaCelsius) {
        return temperaturaCelsius * 1.8 +32;
    }
    public static double celsiusParaKelvin(double temperaturaCelsius) {
        return temperaturaCelsius + 273.15;
    }
    public static double celsiusParaReaumur(double temperaturaCelsius) {
        return temperaturaCelsius * 0.8;
    }
    public static double celsiusParaRankine(double temperaturaCelsius) {
        return (temperaturaCelsius * 1.8 + 491.67);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius: ");
        double temperaturaCelsius = input.nextDouble();

        System.out.println("Fahrenheit: " + celsiusParaFahrenheit(temperaturaCelsius));
        System.out.println("Kelvin: " + celsiusParaKelvin(temperaturaCelsius));
        System.out.println("Réaumur: " + celsiusParaReaumur(temperaturaCelsius));
        System.out.println("Rankine: " + celsiusParaRankine(temperaturaCelsius));

        input.close();
    }

    
}
