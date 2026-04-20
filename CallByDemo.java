public class CallByDemo {

    static void callByValue(int x) {
        x = x + 10;
    }

    static void callByReference(int[] arr) {
        arr[0] = arr[0] + 10;
    }

    public static void main(String[] args) {
        int a = 5;
        System.out.println("Before callByValue: " + a);
        callByValue(a);
        System.out.println("After callByValue: " + a);

        int[] arr = {5};
        System.out.println("Before callByReference: " + arr[0]);
        callByReference(arr);
        System.out.println("After callByReference: " + arr[0]);
    }
}

