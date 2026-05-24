package timus;

import java.util.Scanner;

public class Task1313 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[][] array = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                array[i][j] = in.nextInt();
            }
        }

        for (int sum = 0; sum <= 2 * n - 2; sum++) {
            for (int i = n - 1; i >= 0; i--) {
                int j = sum - i;

                if (j >= 0 && j < n) {
                    System.out.print(array[i][j] + " ");
                }
            }
        }

        in.close();
    }
}