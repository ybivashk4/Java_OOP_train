package org.example.ex07;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = sc.next();
        try {
            Path path = Paths.get(filename);
            String fileContent = Files.readString(path);
            String[] parts = fileContent.trim().split("\\s+");
            double[] my_array = normalize(parts);
            if ((int) my_array[0] <= 0) {
                System.out.println("Input error. Size <= 0");
                return;
            }
            double[] result = handle_input(my_array);
            if (result == null) {
                System.out.println("Input error. Insufficient number of elements");
            } else {
                path = Paths.get("C:\\Users\\Admin\\IdeaProjects\\AP1_Jv_T01-1\\src\\org\\example\\ex07\\result.txt");
                String res = "";
                res += String.valueOf(result[0]);
                res += " ";
                res += String.valueOf(result[1]);

                Files.writeString(path, res);
            }


        } catch (InvalidPathException | IOException e) {
            System.out.println("Input error. File isn't exist");
        }
    }

    private static double[] normalize(String[] parts) {
        double[] arr;
        int i = 0;
        for (String part : parts) {
            if (try_parse(part)) {
                i++;
            }
        }
        arr = new double[i];
        i = 0;
        for (String part : parts) {
            if (try_parse(part)) {
                arr[i++] = Double.parseDouble(part);
            }
        }
        return arr;
    }

    private static boolean try_parse(String part) {
        try {
            Double.parseDouble(part);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static double[] handle_input(double[] parts) {
        int size = (int) parts[0];
        if (size != parts.length - 1) {
            return null;
        }
        System.out.println((int) parts[0]);
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        for (int i = 1; i < parts.length; i++) {
            if (parts[i] > max) {
                max = parts[i];
            }
            if (parts[i] < min) {
                min = parts[i];
            }
            System.out.print(parts[i] + " ");
        }
        System.out.println();
        double[] result = new double[2];
        result[0] = min;
        result[1] = max;
        System.out.println("Saving min and max values in file");
        return result;
    }
}

// C:\Users\Admin\IdeaProjects\AP1_Jv_T01-1\src\org\example\ex07\fileN.txt