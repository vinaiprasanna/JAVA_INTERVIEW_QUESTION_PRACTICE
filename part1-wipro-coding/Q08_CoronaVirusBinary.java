import java.util.Scanner;

// Question 8: CoronaVirus Binary Digit Eater (Right Shift)
public class Q08_CoronaVirusBinary {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        int[] v = new int[count];

        for (int i = 0; i < count; i++) {
            v[i] = sc.nextInt();
        }
        int spikes = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            // If spikes >= 32, all bits of a 32-bit int are shifted out
            int ans = (spikes >= 32) ? 0 : (v[i] >> spikes);
            System.out.print(ans);
        }
        System.out.println();
        sc.close();
    }
}
