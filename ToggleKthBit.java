import java.util.Scanner;

public class ToggleKthBit {
    public static int toggleKthBit(int num, int k) {
        return num ^ (1 << (k-1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number: ");
        int num = sc.nextInt();
        System.out.print("Bit position k: ");
        int k = sc.nextInt();

        int result = toggleKthBit(num, k);
        System.out.println("Number after toggling bit " + k + ": " + result);
        sc.close();
    }
}



