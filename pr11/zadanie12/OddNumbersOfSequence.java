package ru.mirea.egor.pr11.zadanie12;

public class OddNumbersOfSequence {
    public static void main(String[] args) throws java.io.IOException {
        printOddNumbers();
    }

    public static void printOddNumbers() throws java.io.IOException {
        // Читаем число посимвольно
        int num = readNumber();

        if (num == 0) {
            return;
        }

        if (num % 2 != 0) {
            System.out.println(num);
        }

        printOddNumbers();
    }

    private static int readNumber() throws java.io.IOException {
        StringBuilder sb = new StringBuilder();
        int ch;

        while (true) {
            ch = System.in.read();

            // Если цифра
            if (ch >= '0' && ch <= '9') {
                sb.append((char) ch);
            }
            // Если конец числа (пробел, перевод строки и т.д.)
            else if (ch == ' ' || ch == '\n' || ch == '\r' || ch == '\t' || ch == -1) {
                if (sb.length() > 0) {
                    return Integer.parseInt(sb.toString());
                }
                if (ch == -1) return 0;
            }
        }
    }
}
