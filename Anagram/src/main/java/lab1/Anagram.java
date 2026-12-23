package lab1;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in, System.out.charset());

        System.out.print("Введите первую строку: ");
        String first = in.nextLine().toLowerCase().replace(" ", "");

        System.out.print("Введите вторую строку: ");
        String second = in.nextLine().toLowerCase().replace(" ", "");

        if (first.isEmpty() || second.isEmpty()) {
            System.out.println("Строки не должны быть пустыми.");
            return;
        }

        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Строки являются анаграммами.");
        } else {
            System.out.println("Строки не являются анаграммами.");
        }
    }
}
