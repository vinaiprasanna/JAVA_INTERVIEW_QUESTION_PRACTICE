import java.util.Scanner;

// Question 7: Class Monitor Rank Cuts
public class Q07_ClassMonitorRanks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        if (n <= 0) {
            System.out.println(0);
            sc.close();
            return;
        }

        // First student's rank goes into the register without any cut
        int minRank = sc.nextInt();
        long cuts = 0;

        for (long i = 1; i < n; i++) {
            int rank = sc.nextInt();
            if (rank < minRank) {
                minRank = rank;
                cuts++;
            }
        }

        System.out.println(cuts);
        sc.close();
    }
}
