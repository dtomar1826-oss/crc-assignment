import java.util.Scanner;

public class RecursivePower {
    public static double power(double base, int exp) {
        if (exp == 0) return 1;
        if (exp < 0) return 1 / power(base, -exp);
        return base * power(base, exp -1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Base: ");
        double base = sc.nextDouble();
        System.out.print("Exponent: ");
        int exp = sc.nextInt();

        System.out.println("Result: " + power(base, exp));
        sc.close();
    }
}

