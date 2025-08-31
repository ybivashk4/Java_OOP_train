package org.example.ex03;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int MAX_N = 46;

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
        IntegerWrapper num_fibonacci = new IntegerWrapper(0);
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        input_loop(num_fibonacci, sc);
        if (num_fibonacci.value > MAX_N) {
            System.out.println("Too large n");
        } else {
            System.out.println(find_fibonacci(num_fibonacci.value));
        }

    }

    private static boolean input(IntegerWrapper num_fibonacci, Scanner sc) {
        try {
            num_fibonacci.value = sc.nextInt();
            if (num_fibonacci.value < 0) {
                return false;
            }
        } catch (InputMismatchException e) {
            return true;
        }

        return false;
    }

    private static void input_loop(IntegerWrapper num_fibonacci, Scanner sc) {
        while (input(num_fibonacci, sc)) {
            num_fibonacci.reset();
            sc.next();
            System.out.println("Couldn't parse a number. Please, try again");
        }
    }

    private static int find_fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return find_fibonacci(n - 1) + find_fibonacci(n - 2);
    }

}
