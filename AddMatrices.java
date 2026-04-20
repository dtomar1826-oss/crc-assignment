import java.util.Scanner;

public class AddMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] m1 = new int[r][c];
        int[][] m2 = new int[r][c];
        System.out.println("Matrix 1 elements:");
        for (int i=0; i<r; i++)
            for (int j=0; j<c; j++)
                m1[i][j] = sc.nextInt();

        System.out.println("Matrix 2 elements:");
        for (int i=0; i<r; i++)
            for (int j=0; j<c; j++)
                m2[i][j] = sc.nextInt();

        int[][] sum = new int[r][c];
        for (int i=0; i<r; i++)
            for (int j=0; j<c; j++)
                sum[i][j] = m1[i][j] + m2[i][j];

        System.out.println("Sum of matrices:");
        for (int i=0; i<r; i++) {
            for (int j=0; j<c; j++) System.out.print(sum[i][j] + " ");
            System.out.println();
        }
        sc.close();
    }
}
