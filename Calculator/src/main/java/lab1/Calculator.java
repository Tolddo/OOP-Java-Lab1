package lab1;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        try {
            System.out.print("Введите первое число: ");
            double a = Double.parseDouble(in.nextLine().replace(',', '.'));

            System.out.print("Введите знак операции (+, -, *, /): ");
            String operation = in.nextLine().trim();

            System.out.print("Введите второе число: ");
            double b = Double.parseDouble(in.nextLine().replace(',', '.'));

            double result;
            switch (operation) {
                case "+":
                    result = a + b;
                    break;
                case "-":
                    result = a - b;
                    break;
                case "*":
                    result = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        System.out.println("На ноль делить нельзя.");
                        return;
                    }
                    result = a / b;
                    break;
                default:
                    System.out.println("Неизвестная операция.");
                    return;
            }
            System.out.println("Результат: " + result);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода. Введите число.");
        }
    }
}
