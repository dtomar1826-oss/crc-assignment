import java.util.Scanner;

public class LinkedList {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; next = null; }
    }

    Node head;

    public void insert(int data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = node;
    }

    public void delete(int key) {
        if (head == null) return;
        if (head.data == key) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != key) temp = temp.next;
        if (temp.next != null) temp.next = temp.next.next;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert 3 values:");
        for (int i = 0; i < 3; i++) {
            int val = sc.nextInt();
            list.insert(val);
        }
        System.out.print("List: "); list.display();

        System.out.print("Delete value: ");
        int d = sc.nextInt();
        list.delete(d);
        System.out.print("List after deletion: "); list.display();
        sc.close();
    }
}

