import java.util.Scanner;

public class InsertElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        System.out.print("Elements: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Element to insert: ");
        int ele = sc.nextInt();
        System.out.print("Position (1-based): ");
        int pos = sc.nextInt();

        if (pos < 1 || pos > n + 1) {
            System.out.println("Invalid position");
            sc.close();
            return;
        }

        for (int i = n; i >= pos; i--) arr[i] = arr[i - 1];

        arr[pos - 1] = ele;

        System.out.println("Array after insertion:");
        for (int i = 0; i <= n; i++) System.out.print(arr[i] + " ");
        System.out.println();
        sc.close();
    }
}