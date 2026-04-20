import java.util.Scanner;

public class DiamondShape {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows (half diamond height): ");
        int n = sc.nextInt();

        // Upper pyramid
        for (int i = 1; i <= n; i++) {
            for (int sp = 1; sp <= n - i; sp++) System.out.print(" ");
            for (int st = 1; st <= 2 * i - 1; st++) System.out.print("*");
            System.out.println();
        }

        // Lower inverted pyramid
        for (int i = n - 1; i >= 1; i--) {
            for (int sp = 1; sp <= n - i; sp++) System.out.print(" ");
            for (int st = 1; st <= 2 * i - 1; st++) System.out.print("*");
            System.out.println();
        }
        sc.close();
    }
}