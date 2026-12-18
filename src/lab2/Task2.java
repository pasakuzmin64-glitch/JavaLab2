package lab2;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int number = scanner.nextInt();

        if (number % 5 == 2 && number % 7 == 1) {
            System.out.println("Число удовлетворяет обоим условиям");
        } else {
            System.out.println("Число не удовлетворяет условиям");
        }

        scanner.close();
    }
}