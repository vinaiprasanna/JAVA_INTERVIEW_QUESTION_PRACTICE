import java.util.Scanner;

// Question 3: Left Rotation
public class Q03_LeftRotation {

    static int[] rotLeft(int[] a, int d) {
        int n = a.length;
        d = d % n;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = a[(i + d) % n];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] rotated = rotLeft(a, d);
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(rotated[i]);
        }
        System.out.println();
        sc.close();
    }
}
