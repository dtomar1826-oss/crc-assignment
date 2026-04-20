import java.util.Scanner;

public class PascalsTriangle {
    public static int factorial(int n) {
        int f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }

    public static int nCr(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int rows = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int sp = 0; sp < rows - i - 1; sp++) System.out.print(" ");
            for (int j = 0; j <= i; j++) System.out.print(nCr(i, j) + " ");
            System.out.println();
        }
        sc.close();
    }
}




