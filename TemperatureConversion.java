 import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        System.out.print("Convert to (C)elsius or (F)ahrenheit? ");
        char ch = sc.next().toUpperCase().charAt(0);

        if (ch == 'C') {
            // Fahrenheit to Celsius
            double celsius = (temp - 32) * 5 / 9;
            System.out.printf("%.2f F = %.2f C%n", temp, celsius);
        } else if (ch == 'F') {
            // Celsius to Fahrenheit
            double fahrenheit = (temp * 9 / 5) + 32;
            System.out.printf("%.2f C = %.2f F%n", temp, fahrenheit);
        } else {
            System.out.println("Invalid option.");
        }
        sc.close();
    }
}
 
    

