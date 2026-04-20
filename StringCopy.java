import java.util.Scanner;

public class StringCopy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter source string: ");
        String src = sc.nextLine();

        // Copy by character iteration
        char[] dst = new char[src.length()];
        for (int i = 0; i < src.length(); i++) {
            dst[i] = src.charAt(i);
        }
        String copied = new String(dst);

        System.out.println("Copied string: " + copied);
        sc.close();
    }
}

