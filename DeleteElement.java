import java.util.Scanner;

public class DeleteElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Elements: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Position to delete (1-based): ");
        int pos = sc.nextInt();

        if (pos < 1 || pos > n) {
            System.out.println("Invalid position");
            sc.close();
            return;
        }

        for (int i = pos - 1; i < n - 1; i++)
            arr[i] = arr[i + 1];

        System.out.println("Array after deletion:");
        for (int i = 0; i < n - 1; i++) System.out.print(arr[i] + " ");
        System.out.println();
        sc.close();
    }
}