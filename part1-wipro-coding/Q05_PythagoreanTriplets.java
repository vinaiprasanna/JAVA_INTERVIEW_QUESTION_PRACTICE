import java.util.Scanner;

// Question 5: Generate Pythagorean Triplets up to a given limit
public class Q05_PythagoreanTriplets {

    static void generateTriplets(int limit) {
        int a, b, c = 0;
        int m = 2;

        // Using Euclid's formula: a = m^2 - n^2, b = 2mn, c = m^2 + n^2
        while (c < limit) {
            for (int n = 1; n < m; n++) {
                a = m * m - n * n;
                b = 2 * m * n;
                c = m * m + n * n;

                if (c > limit) {
                    break;
                }
                System.out.println(a + " " + b + " " + c);
            }
            m++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int limit = sc.nextInt();
        generateTriplets(limit);
        sc.close();
    }
}
