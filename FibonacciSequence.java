import java.util.Scanner;

public class FibonacciSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1;
        System.out.print("Fibonacci: " + a);
        for (int i = 2; i <= n; i++) {
            System.out.print(" " + b);
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
        sc.close();
    }
}