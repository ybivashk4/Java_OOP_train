package org.example.ex09;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        sc.nextLine();
        ArrayList<String> arrList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            arrList.add(sc.nextLine());
        }
        String word = sc.nextLine();
        ArrayList<String> res = new ArrayList<>();
        for (String s : arrList) {
            if (find(s, word)) {
                res.add(s);
            }
        }

        for (int i = 0; i < res.size(); i++) {
            System.out.print(res.get(i));
            if (i != res.size() - 1) {
                System.out.print(", ");
            }
        }

    }

    private static boolean find(String src, String word) {
        if (src.length() < word.length()) {
            return false;
        }
        boolean flag = true;
        try {
            for (int i = 0; i < src.length(); i++) {
                if (src.charAt(i) == word.charAt(0)) {
                    for (int j = 1; j < word.length(); j++) {
                        if (src.charAt(i + j) != word.charAt(j)) {
                            flag = false;
                            break;
                        }
                    }
                    if (flag) {
                        return true;
                    } else {
                        flag = true;
                    }
                }
            }
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
        return false;
    }
}
