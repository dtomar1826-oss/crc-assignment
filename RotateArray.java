import java.util.Scanner;

public class RotateArray {
    public static void rotateRight(int[] arr, int n) {
        int len = arr.length;
        n %= len;
        reverse(arr, 0, len - 1);
        reverse(arr, 0, n - 1);
        reverse(arr, n, len - 1);
    }

    public static void rotateLeft(int[] arr, int n) {
        int len = arr.length;
        n %= len;
        reverse(arr, 0, n - 1);
        reverse(arr, n, len - 1);
        reverse(arr, 0, len - 1);
    }

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++; end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Size of array: ");
        int len = sc.nextInt();
        int[] arr = new int[len];
        System.out.print("Array elements: ");
        for (int i = 0; i < len; i++) arr[i] = sc.nextInt();

        System.out.print("Rotate Left (L) or Right (R)?: ");
        char dir = sc.next().toUpperCase().charAt(0);
        System.out.print("Number of positions to rotate: ");
        int n = sc.nextInt();

        if (dir == 'L')
            rotateLeft(arr, n);
        else if (dir == 'R')
            rotateRight(arr, n);
        else {
            System.out.println("Invalid direction");
            sc.close();
            return;
        }

        System.out.print("Array after rotation: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}