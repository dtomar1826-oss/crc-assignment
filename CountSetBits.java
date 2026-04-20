import java.util.Scanner;

public class CountSetBits {
    public static int countSetBits(int num) {
        int count = 0;
        while (num != 0) {
            count += (num & 1);
            num >>>= 1;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number: ");
        int num = sc.nextInt();

        System.out.println("Set bits count: " + countSetBits(num));
        sc.close();
    }
}
