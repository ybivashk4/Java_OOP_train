package org.example.ex10;

import java.util.ArrayList;
import java.util.InputMismatchException;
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
        ArrayList<User> users = new ArrayList<>();
        IntegerWrapper num_of_users = new IntegerWrapper(0);
        Scanner sc = new Scanner(System.in);
        input_loop(num_of_users, sc, Main::input);
        for (int i = 0; i < num_of_users.value; i++) {
            User temp_user = new User(0, "");
            input_loop(temp_user, sc, Main::input);
            if (temp_user.getAge() <= 0) {
                num_of_users.value++;
            }
            users.add(temp_user);
        }
        users.stream().filter(user -> user.getAge() <= 0).forEach(user -> System.out.println("Incorrect input. Age <= 0 "));
        users.stream().filter(user -> user.getAge() >= 18).forEach(user -> System.out.print(user + " "));

    }


    private static boolean input(IntegerWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.nextInt();
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }

    private static boolean input(User input_value, Scanner sc) {
        try {
            input_value.setName(sc.next());
            input_value.setAge(sc.nextInt());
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

}
