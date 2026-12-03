import java.util.HashSet;
import java.util.Scanner;

// Question 1: Sock Merchant
public class Q01_SockMerchant {

    static int sockMerchant(int n, int[] ar) {
        HashSet<Integer> unpaired = new HashSet<>();
        int pairs = 0;

        for (int i = 0; i < n; i++) {
            int color = ar[i];
            if (unpaired.contains(color)) {
                unpaired.remove(color);
                pairs++;
            } else {
                unpaired.add(color);
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];
        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        System.out.println(sockMerchant(n, ar));
        sc.close();
    }
}
