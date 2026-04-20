import java.util.Scanner;

public class NumberChecks {

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    public static boolean isArmstrong(int n) {
        int original = n, sum = 0, digits = String.valueOf(n).length();
        while (n != 0) {
            int d = n % 10;
            sum += Math.pow(d, digits);
            n /= 10;
        }
        return sum == original;
    }

    public static boolean isPerfect(int n) {
        int sumDiv = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) sumDiv += i;
        }
        return sumDiv == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println(n + " is " + (isPrime(n) ? "" : "not ") + "prime.");
        System.out.println(n + " is " + (isArmstrong(n) ? "" : "not ") + "Armstrong.");
        System.out.println(n + " is " + (isPerfect(n) ? "" : "not ") + "perfect.");
        sc.close();
    }
}
