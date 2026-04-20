import java.util.Scanner;

public class ReadPrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int i = sc.nextInt();
        System.out.print("Enter float: ");
        float f = sc.nextFloat();
        System.out.print("Enter char: ");
        char c = sc.next().charAt(0);

        System.out.println("Integer: " + i);
        System.out.println("Float: " + f);
        System.out.println("Char: " + c);
        sc.close();
    }
}