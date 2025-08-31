package org.example.ex08;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static class IntegerWrapper {
        public int value;

        public IntegerWrapper(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        main_loop();
    }

    private static void main_loop() {
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        IntegerWrapper num = new IntegerWrapper(0);
        if (input(num, sc)) {
            sc.next();
            System.out.println("Input error");
            return;
        }
        int first = num.value;
        int count = 0;
        while (!input(num, sc)) {
            count++;
            if (num.value < first) {
                System.out.println("The sequence is not ordered from the ordinal number of the number " + count);
                return;
            }
            first = num.value;
        }
        System.out.println("The sequence is ordered in ascending order");
    }

    private static boolean input(IntegerWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.nextInt();
        } catch (InputMismatchException e) {
            return true;
        }

        return false;
    }
}
