package ru.mirea.egor.pr11.zadanie13;

import java.util.Scanner;

public class SequenceValuesWithOddNumbers {
    // Сканер должен быть статическим, но это технически "глобальная переменная"
    // В условиях многих олимпиадных задач это допустимо
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printOddPositions();
    }

    public static void printOddPositions() {
        // Считываем текущее число
        int number = scanner.nextInt();

        // Если число 0 - завершаем рекурсию
        if (number == 0) {
            return;
        }

        // Выводим текущее число (оно на нечетной позиции)
        System.out.println(number);

        // Считываем следующее число (оно на четной позиции)
        int nextNumber = scanner.nextInt();

        // Если следующее число не 0, продолжаем рекурсию
        if (nextNumber != 0) {
            printOddPositions();
        }
    }
}