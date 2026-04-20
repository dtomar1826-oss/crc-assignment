import java.util.Scanner;

public class InterestCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Rate of interest (%): ");
        double rate = sc.nextDouble();

        System.out.print("Time period (years): ");
        double time = sc.nextDouble();

        // Simple Interest
        double simpleInterest = (principal * rate * time) / 100;
        System.out.printf("Simple Interest = %.2f%n", simpleInterest);

        // Compound Interest (annually)
        double compoundInterest = principal * Math.pow(1 + rate / 100, time) - principal;
        System.out.printf("Compound Interest = %.2f%n", compoundInterest);

        sc.close();
    }
}