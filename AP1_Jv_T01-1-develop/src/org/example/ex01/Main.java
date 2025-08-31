package org.example.ex01;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import static java.lang.Double.isNaN;
import static java.lang.Math.pow;
import static java.lang.Math.sqrt;


public class Main {
    private final static int NOTRIANGLE = -1;

    private static class Triangle {
        double x1 = 0, y1 = 0, x2 = 0, y2 = 0, x3 = 0, y3 = 0;

        @Override
        public String toString() {
            return "x1 = " + x1 + ", x2 = " + x2 + ", x3 = " + x3 + ", y1 = " + y1 + ", y2 = " + y2 + ", y3 = " + y3;
        }

        public void reset() {
            x1 = 0;
            y1 = 0;
            x2 = 0;
            y2 = 0;
            x3 = 0;
            y3 = 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
        Triangle myTriangle = new Triangle();
        input_loop(myTriangle, sc);
        double perimeter = calculate_perimeter(myTriangle);
        if (perimeter == NOTRIANGLE) {
            System.out.println("It isn't triangle");
        } else {
            System.out.printf(Locale.ENGLISH, "Perimeter: %.3f", perimeter);
        }
    }

    private static void input_loop(Triangle myTriangle, Scanner sc) {
        while (input(myTriangle, sc)) {
            myTriangle.reset();
            sc.next();
            System.out.println("Couldn't parse a number. Please, try again");
        }


    }

    private static boolean is_triangle(Triangle myTriangle) {
        boolean is_triangle = !(
                (myTriangle.x1 == myTriangle.x2 && myTriangle.y1 == myTriangle.y2) ||
                        (myTriangle.x2 == myTriangle.x3 && myTriangle.y2 == myTriangle.y3) ||
                        (myTriangle.x3 == myTriangle.x1 && myTriangle.y3 == myTriangle.y1)
        ); // одинаковая координата

        is_triangle = is_triangle && !((myTriangle.x1 == myTriangle.x2 && myTriangle.x2 == myTriangle.x3) ||
                (myTriangle.y1 == myTriangle.y2 && myTriangle.y2 == myTriangle.y3)); // лежат на одной прямой
        return is_triangle;
    }

    private static double calculate_perimeter(Triangle myTriangle) {
        double perimeter;
        if (is_triangle(myTriangle)) {
            perimeter = sqrt(pow(myTriangle.x1 - myTriangle.x2, 2) + pow(myTriangle.y1 - myTriangle.y2, 2)) +
                    sqrt(pow(myTriangle.x2 - myTriangle.x3, 2) + pow(myTriangle.y2 - myTriangle.y3, 2)) +
                    sqrt(pow(myTriangle.x3 - myTriangle.x1, 2) + pow(myTriangle.y3 - myTriangle.y1, 2));
            if (isNaN(perimeter)) {
                perimeter = NOTRIANGLE; // защита на случай косяка в s_triangle
            }
        } else {
            perimeter = NOTRIANGLE;
        }


        return perimeter;
    }

    /**
     * @param myTriangle - параметр, в который идёт запись данных
     * @param sc         - scanner который считывает данные из stdin
     * @return error
     */
    private static boolean input(Triangle myTriangle, Scanner sc) {
        try {
            myTriangle.x1 = sc.nextDouble();
            myTriangle.y1 = sc.nextDouble();
            myTriangle.x2 = sc.nextDouble();
            myTriangle.y2 = sc.nextDouble();
            myTriangle.x3 = sc.nextDouble();
            myTriangle.y3 = sc.nextDouble();
        } catch (InputMismatchException e) {
            return true;
        }

        return false;
    }

}
