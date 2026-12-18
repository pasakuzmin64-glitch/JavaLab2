package lab2;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int number = scanner.nextInt();

        int thousands = (int) (Math.abs((long) number) / 1000 % 10);

        System.out.println("Четвёртая цифра справа: " + thousands);

        scanner.close();
    }
}