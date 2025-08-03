package umniproga;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите 3 числа: ");
            try {
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                int c = scanner.nextInt();
                boolean hasmultiple5 = false;
                if (a % 5 == 0) {
                    System.out.printf("a=%d\n", a);
                    hasmultiple5 = true;
                }
                if (b % 5 == 0) {
                    System.out.printf("b=%d\n", b);
                    hasmultiple5 = true;
                }
                if (c % 5 == 0) {
                    System.out.printf("c=%d\n", c);
                    hasmultiple5 = true;
                }
                if (!hasmultiple5) {
                    System.out.println("Нет значений, кратных 5");
                }
                if (b == 0) {
                    System.err.println("b = 0, а на 0 делить нельзя!");
                } else {
                    System.out.println("Результат целочисленного деления a на b: " + (a / b));
                    System.out.println("Результат деления a на b: " + ((double) a / b));
                    double div = (double) a / b;
                    System.out.println("Результат деления a на b с округлением в большую сторону: " + (int) Math.ceil(div));
                    System.out.println("Результат деления a на b с округлением в меньшую сторону: " + (int) Math.floor(div));
                    System.out.println("Результат деления a на b с математическим округлением: " + (int) Math.round(div));
                }
                if (c == 0) {
                    System.err.println("c = 0, а на 0 делить нельзя!");
                } else {
                    System.out.println("Остаток от деления b на c: " + (b % c));
                    System.out.println("Наименьшее значение из a и b: " + Math.min(a, b));
                    System.out.println("Наибольшее значение из b и c: " + Math.max(b, c));
                }
            } catch (InputMismatchException e) {
                System.err.println("Ошибка: пожалуйста, введите целые числа!");
            }
        }
    }
}