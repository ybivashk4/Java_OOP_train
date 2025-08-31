package org.example.ex02;


import java.util.ArrayList;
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

    private static class StringWrapper {
        public String value;

        public StringWrapper(String value) {
            this.value = value;
        }

        public boolean equals(String o) {
            return value.equals(o);
        }
    }

    private static class DoubleWrapper {
        public double value;

        public DoubleWrapper(double value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        IntegerWrapper size = new IntegerWrapper(0);
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        ArrayList<Animal> pets;
        pets = new ArrayList<>();
        input_loop(size, sc, "Couldn't parse a number. Please, try again", Main::input);
        if (size.value <= 0) {
            System.out.println("Incorrect input.");
        }
        for (int i = 0; i < size.value; i++) {

            StringWrapper animalType = new StringWrapper("");
            StringWrapper animalName = new StringWrapper("");
            IntegerWrapper animalAge = new IntegerWrapper(0);
            DoubleWrapper animalWeight = new DoubleWrapper(0);
            size.value -= input_loop(animalType, sc, "Incorrect input. Unsupported pet type", Main::input_t);
            input_loop(animalName, sc, "Incorrect input.", Main::input);
            input_loop(animalAge, sc, "Couldn't parse a number. Please, try again", Main::input);
            if (animalAge.value <= 0) {
                System.out.println(" Incorrect input. Age <= 0 ");
                continue;
            }
            input_loop(animalWeight, sc, "Couldn't parse a number. Please, try again", Main::input);
            if (animalWeight.value <= 0e-8) {
                System.out.println(" Incorrect input. Mass <= 0 ");
                continue;
            }

            if (animalType.equals("cat")) {
                pets.add(new Cat(animalName.value, animalAge.value, animalWeight.value));
            } else {
                pets.add(new Dog(animalName.value, animalAge.value, animalWeight.value));
            }
        }
        for (Animal animal : pets) {
            System.out.printf(animal.toString() + "\n");
        }
    }

    /**
     * @return количество неправильных попыток ввода
     */
    private static <T> int input_loop(T input_value, Scanner sc, String errorMessage, BiFunction<T, Scanner, Boolean> input) {
        int count = 0;
        while (input.apply(input_value, sc)) {
            if (input_value instanceof IntegerWrapper || input_value instanceof DoubleWrapper) {
                sc.next();
            }
            System.out.println(errorMessage);
            count++;
        }
        return count;
    }

    private static boolean input(IntegerWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.nextInt();
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }

    private static boolean input(DoubleWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.nextDouble();
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }

    private static boolean input_t(StringWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.next();
            if (!(input_value.equals("cat") || input_value.equals("dog"))) {
                return true;
            }
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }

    private static boolean input(StringWrapper input_value, Scanner sc) {
        try {
            input_value.value = sc.next();
        } catch (InputMismatchException e) {
            return true;
        }
        return false;
    }

}
