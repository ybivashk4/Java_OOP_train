package org.example.ex05;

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
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        IntegerWrapper size = new IntegerWrapper(0);
        input_loop(size, sc, Main::input);
        if (size.value <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }
        int[] my_array = new int[size.value];
        input_loop(my_array, sc, Main::input);
        int[] res_array = calculate_elements(my_array);
        if (res_array == null) {
            System.out.println("There are no such elements");
        } else {
            out_array(res_array);
        }
    }

    private static void out_array(int[] arr) {
        for (int item : arr) {
            System.out.print(item + " ");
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

    private static int get_last_digit(int num) {
        return num % 10;
    }

    private static int get_first_digit(int num) {
        while (num >= 10) num /= 10;
        return num % 10;
    }

    private static int[] calculate_elements(int[] my_array) {
        int[] new_array;
        int count = 0;
        for (int item : my_array) {
            if (get_last_digit(item) == get_first_digit(item)) {
                count++;
            }
        }
        if (count == 0) return null;
        new_array = new int[count];
        count = 0;
        for (int j : my_array) {
            if (get_last_digit(j) == get_first_digit(j)) {
                new_array[count++] = j;
            }
        }

        return new_array;

    }

}
