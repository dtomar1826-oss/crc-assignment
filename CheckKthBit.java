import java.util.Scanner;

public class CheckKthBit {
    public static boolean isKthBitSet(int num, int k) {
        return (num & (1 << (k-1))) != 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number: ");
        int num = sc.nextInt();
        System.out.print("Bit position k: ");
        int k = sc.nextInt();

        System.out.println("Is bit " + k + " set? " + isKthBitSet(num, k));
        sc.close();
    }
}

