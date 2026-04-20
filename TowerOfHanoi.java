import java.util.Scanner;

public class TowerOfHanoi {
    public static void tower(int n, char src, char dest, char aux) {
        if (n == 1) {
            System.out.printf("Move disk 1 from %c to %c%n", src, dest);
            return;
        }
        tower(n-1, src, aux, dest);
        System.out.printf("Move disk %d from %c to %c%n", n, src, dest);
        tower(n-1, aux, dest, src);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of disks: ");
        int n = sc.nextInt();
        tower(n, 'A', 'C', 'B');
        sc.close();
    }
}


