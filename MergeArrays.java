import java.util.Scanner;

public class MergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Size of 1st array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.print("Elements of 1st array: ");
        for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();

        System.out.print("Size of 2nd array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.print("Elements of 2nd array: ");
        for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();

        int[] merged = new int[n1 + n2];
        int i = 0;
        for (; i < n1; i++) merged[i] = arr1[i];
        for (int j = 0; j < n2; j++, i++) merged[i] = arr2[j];

        System.out.print("Merged array: ");
        for (int val : merged) System.out.print(val + " ");
        System.out.println();
        sc.close();
    }
}