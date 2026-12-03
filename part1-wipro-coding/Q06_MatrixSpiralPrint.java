import java.util.Scanner;

// Question 6: Print a given matrix in spiral form
public class Q06_MatrixSpiralPrint {

    static void spiralPrint(int[][] mat) {
        if (mat.length == 0 || mat[0].length == 0) {
            return;
        }

        int rStart = 0, rEnd = mat.length - 1;
        int cStart = 0, cEnd = mat[0].length - 1;
        StringBuilder sb = new StringBuilder();

        while (rStart <= rEnd && cStart <= cEnd) {
            for (int j = cStart; j <= cEnd; j++) {
                sb.append(mat[rStart][j]).append(" ");
            }
            rStart++;

            for (int i = rStart; i <= rEnd; i++) {
                sb.append(mat[i][cEnd]).append(" ");
            }
            cEnd--;

            if (rStart <= rEnd) {
                for (int j = cEnd; j >= cStart; j--) {
                    sb.append(mat[rEnd][j]).append(" ");
                }
                rEnd--;
            }

            if (cStart <= cEnd) {
                for (int i = rEnd; i >= rStart; i--) {
                    sb.append(mat[i][cStart]).append(" ");
                }
                cStart++;
            }
        }

        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] mat = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        spiralPrint(mat);
        sc.close();
    }
}
