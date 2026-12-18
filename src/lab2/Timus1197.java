package lab2;

import java.util.Scanner;

public class Timus1197 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int[] dx = {1, 1, 2, 2, -1, -1, -2, -2};
        int[] dy = {2, -2, 1, -1, 2, -2, 1, -1};

        for (int i = 0; i < n; i++) {
            String position = scanner.next();

            int x = position.charAt(0) - 'a';
            int y = position.charAt(1) - '1';

            int count = 0;

            for (int j = 0; j < 8; j++) {
                int newX = x + dx[j];
                int newY = y + dy[j];

                if (newX >= 0 && newX < 8 &&
                    newY >= 0 && newY < 8) {
                    count++;
                }
            }

            System.out.println(count);
        }

        scanner.close();
    }
}