import java.util.Scanner;

// Question 2: Counting Valleys
public class Q02_CountingValleys {

    static int countingValleys(int n, String path) {
        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {
            char step = path.charAt(i);
            if (step == 'U') {
                level++;
                // If Gary just stepped up back to sea level, a valley ended
                if (level == 0) {
                    valleys++;
                }
            } else if (step == 'D') {
                level--;
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String path = sc.next();

        System.out.println(countingValleys(n, path));
        sc.close();
    }
}
