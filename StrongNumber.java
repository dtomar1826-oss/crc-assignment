import java.util.Scanner;

public class StrongNumber {
    public static int factorial(int n) {
        int f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;

        while (n != 0) {
            int d = n % 10;
            sum += factorial(d);
            n /= 10;
        }

        if (sum == original)
            System.out.println(original + " is a Strong number.");
        else
            System.out.println(original + " is not a Strong number.");
        sc.close();
    }
}

