import java.util.Scanner;

public class TemperatureConverter {

    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter temperature: ");
        double temperature = scanner.nextDouble();
        
        System.out.println("Convert to (1: Fahrenheit, 2: Celsius): ");
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            double result = celsiusToFahrenheit(temperature);
            System.out.println(temperature + " Celsius is " + result + " Fahrenheit.");
        } else if (choice == 2) {
            double result = fahrenheitToCelsius(temperature);
            System.out.println(temperature + " Fahrenheit is " + result + " Celsius.");
        } else {
            System.out.println("Invalid choice.");
        }
        
        scanner.close();
    }
}
