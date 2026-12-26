import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Temperature Converter ===");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.print("Choose an option (1-3): ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            return;
        }
        int choice = input.nextInt();

        System.out.print("Enter the temperature: ");

        if (!input.hasNextDouble()) {
            System.out.println("Invalid temperature. Please enter a number.");
            return;
        }
        double temp = input.nextDouble();

        if (choice == 1) {
            double result = (temp * 9 / 5) + 32;
            System.out.printf("%.2f °C = %.2f °F%n", temp, result);
        } else if (choice == 2) {
            double result = (temp - 32) * 5 / 9;
            System.out.printf("%.2f °F = %.2f °C%n", temp, result);
        } else if (choice == 3) {
            double result = temp + 273.15;
            System.out.printf("%.2f °C = %.2f K%n", temp, result);
        } else {
            System.out.println("Invalid choice. Please enter 1, 2, or 3.");
        }

        input.close();
    }
}
