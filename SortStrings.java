import java.util.Scanner;
import java.util.Arrays;

public class SortStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("String " + (i+1) + ": ");
            arr[i] = sc.nextLine();
        }

        Arrays.sort(arr);

        System.out.println("Sorted strings:");
        for (String s : arr) System.out.println(s);
        sc.close();
    }
}