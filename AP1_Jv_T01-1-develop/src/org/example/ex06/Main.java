package org.example.ex06;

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
        double[] my_array = new double[size.value];
        input_loop(my_array, sc, Main::input);
        selectionSort(my_array);
        out_array(my_array);
    }

    private static void out_array(double[] arr) {
        for (double item : arr) {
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

    private static boolean input(double[] input_value, Scanner sc) {
        try {
            for (int i = 0; i < input_value.length; i++) {
                input_value[i] = sc.nextDouble();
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

    private static void selectionSort(double[] my_array) {

        for (int i = 0; i < my_array.length - 1; i++) {
            int min_ind = i;
            for (int j = i + 1; j < my_array.length; j++) {
                if (my_array[j] < my_array[min_ind]) {
                    min_ind = j;
                }
            }
            double temp = my_array[min_ind];
            my_array[min_ind] = my_array[i];
            my_array[i] = temp;
        }

    }

}
