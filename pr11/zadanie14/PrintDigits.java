package ru.mirea.egor.pr11.zadanie14;

import java.util.Scanner;

public class PrintDigits {
    // Рекурсивная функция - полностью соответствует условиям
    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
        } else {
            printDigits(n / 10);
            System.out.println(n % 10);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        // Вызов рекурсивной функции, которая соответствует всем условиям
        printDigits(N);

        scanner.close();
    }
}