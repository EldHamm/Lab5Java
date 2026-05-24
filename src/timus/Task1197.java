package timus;

import java.util.Scanner;

public class Task1197 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int tests = in.nextInt();

        for (int i = 0; i < tests; i++) {
            String position = in.next();

            int x = position.charAt(0) - 'a' + 1;
            int y = position.charAt(1) - '0';

            int count = 0;

            int[] dx = {2, 2, -2, -2, 1, 1, -1, -1};
            int[] dy = {1, -1, 1, -1, 2, -2, 2, -2};

            for (int j = 0; j < 8; j++) {
                int newX = x + dx[j];
                int newY = y + dy[j];

                if (newX >= 1 && newX <= 8 && newY >= 1 && newY <= 8) {
                    count++;
                }
            }

            System.out.println(count);
        }

        in.close();
    }
}