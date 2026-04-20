import java.util.Scanner;

public class RemoveNonAlphabets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();

        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c))
                sb.append(c);
        }

        System.out.println("Only alphabets: " + sb.toString());
        sc.close();
    }
}
