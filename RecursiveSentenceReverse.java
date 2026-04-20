import java.util.Scanner;

public class RecursiveSentenceReverse {
    public static void reverseWords(String[] words, int index) {
        if (index < 0) return;
        System.out.print(words[index] + " ");
        reverseWords(words, index - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String[] words = sentence.trim().split("\\s+");
        reverseWords(words, words.length - 1);
        System.out.println();
        sc.close();
    }
}