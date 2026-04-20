import java.util.Scanner;

public class RecursiveSum {
    public static int sumNatural(int n) {
        if (n == 1) return 1;
        return n + sumNatural(n -1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Sum of first " + n + " natural numbers = " + sumNatural(n));
        sc.close();
    }
}
