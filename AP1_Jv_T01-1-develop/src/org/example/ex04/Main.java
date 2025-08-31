package org.example.ex04;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.BiFunction;

public class Main {

    private static class IntegerWrapper {
        public int value;

        public IntegerWrapper(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        IntegerWrapper size = new IntegerWrapper(0);
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        input_loop(size, sc, Main::input);
        if (size.value <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }
        int[] my_array = new int[size.value];
        input_loop(my_array, sc, Main::input);
        int avg = calculate_avg(my_array);
        if (avg == 0) {
            System.out.println("There are no negative elements");
        } else {
            System.out.println(avg);
        }
    }

    private static boolean input(IntegerWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.nextInt();
        } catch (InputMismatchException e) {
            return true;
        }

        return false;
    }

    private static boolean input(int[] input_value, Scanner sc) {
        try {
            for (int i = 0; i < input_value.length; i++) {
                input_value[i] = sc.nextInt();
            }
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }


    private static <T> void input_loop(T input_value, Scanner sc, BiFunction<T, Scanner, Boolean> input) {
        while (input.apply(input_value, sc)) {
            sc.next();
            System.out.println("Couldn't parse a number. Please, try again");
        }
    }

    private static int calculate_avg(int[] my_array) {
        int avg = 0;
        int count_negative = 0;
        for (int j : my_array) {
            if (j < 0) {
                count_negative++;
                avg += j;
            }
        }
        if (count_negative > 0) {
            avg /= count_negative;
        }
        return avg;
    }
}
