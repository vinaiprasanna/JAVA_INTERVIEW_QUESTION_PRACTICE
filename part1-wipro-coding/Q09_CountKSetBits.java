import java.util.Scanner;

// Question 9: Count numbers less than n with exactly k set bits
public class Q09_CountKSetBits {

    static int countSetBits(int num) {
        int bits = 0;
        while (num > 0) {
            num = num & (num - 1);
            bits++;
        }
        return bits;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;
        for (int i = 1; i < n; i++) {
            if (countSetBits(i) == k) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
