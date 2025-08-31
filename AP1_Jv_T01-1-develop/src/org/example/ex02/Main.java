package org.example.ex02;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    /**
     * Класс для того, чтобы можно было изменять int в методе
     */
    private static class IntegerWrapper {
        public int value;

        public IntegerWrapper(int value) {
            this.value = value;
        }

        public void reset() {
            value = 0;
        }
    }

    public static void main(String[] args) {
        IntegerWrapper seconds = new IntegerWrapper(0);
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        input_loop(seconds, sc);
        int[] time = calculate_time(seconds.value);
        if (time != null) {
            System.out.printf("%02d:%02d:%02d", time[0], time[1], time[2]);
        } else {
            System.out.println("Incorrect time");
        }

    }

    /**
     * @param seconds - параметр, в который идёт запись данных
     * @param sc      - scanner который считывает данные из stdin
     * @return error
     */
    private static boolean input(IntegerWrapper seconds, Scanner sc) {
        try {
            seconds.value = sc.nextInt();
        } catch (InputMismatchException e) {
            return true;
        }

        return false;
    }

    private static void input_loop(IntegerWrapper seconds, Scanner sc) {
        while (input(seconds, sc)) {
            seconds.reset();
            sc.next();
            System.out.println("Couldn't parse a number. Please, try again");
        }
    }

    private static int[] calculate_time(int seconds) {
        int[] res = new int[3];
        if (seconds < 0) {
            return null;
        } else {
            res[0] = seconds / 3600;
            seconds -= res[0] * 3600;
            res[1] = seconds / 60;
            seconds -= res[1] * 60;
            res[2] = seconds;
            return res;
        }
    }

}
