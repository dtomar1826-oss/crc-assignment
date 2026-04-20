import java.util.Scanner;

public class StringConcatenate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        char[] result = new char[s1.length() + s2.length()];
        for (int i = 0; i < s1.length(); i++) result[i] = s1.charAt(i);
        for (int i = 0; i < s2.length(); i++) result[s1.length() + i] = s2.charAt(i);

        System.out.println("Concatenated string: " + new String(result));
        sc.close();
    }
}
