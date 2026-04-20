import java.util.Scanner;

public class FullPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int sp = 1; sp <= rows - i; sp++) System.out.print(" ");
            for (int st = 1; st <= 2 * i - 1; st++) System.out.print("*");
            System.out.println();
        }
        sc.close();
    }
}
