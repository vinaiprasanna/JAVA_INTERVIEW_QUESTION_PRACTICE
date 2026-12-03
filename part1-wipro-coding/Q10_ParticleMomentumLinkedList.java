import java.util.Scanner;

// Question 10: Total Momentum from Linked List of Particles
public class Q10_ParticleMomentumLinkedList {

    static class Node {
        int mass;
        int velocity;
        Node next;

        Node(int mass, int velocity) {
            this.mass = mass;
            this.velocity = velocity;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            int v = sc.nextInt();
            Node newNode = new Node(m, v);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        long totalMomentum = 0;
        Node curr = head;
        while (curr != null) {
            totalMomentum += (long) curr.mass * curr.velocity;
            curr = curr.next;
        }

        System.out.println(totalMomentum);
        sc.close();
    }
}
