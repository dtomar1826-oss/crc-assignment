import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = Character.toLowerCase(sc.next().charAt(0));

        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
            System.out.println(c + " is a vowel");
        else if (c >= 'a' && c <= 'z')
            System.out.println(c + " is a consonant");
        else
            System.out.println("Invalid input");
        sc.close();
    }
}

