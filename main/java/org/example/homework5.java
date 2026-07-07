package org.example;

import java.util.Scanner;

public class homework5 {
    public static void main(String[] args) {

        System.out.println("\nЗадание №1. Оператор Switch.\n");
        System.out.println("Напиши программу, которая выводит, к какому времени года относится месяц.");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер месяца (1-12): ");
        int month = scanner.nextInt();

        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("Зима");
                break;

            case 3:
            case 4:
            case 5:
                System.out.println("Весна");
                break;

            case 6:
            case 7:
            case 8:
                System.out.println("Лето");
                break;

            case 9:
            case 10:
            case 11:
                System.out.println("Осень");
                break;

            default:
                System.out.println("Некорректный номер месяца");
        }

        scanner.close();
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        System.out.println("\nЗадание №2. Циклический оператор for.\n\n");
        System.out.println("Выведи таблицу умножения на 5 с помощью цикла for.");

        int number = 5;

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        System.out.println("\nЗадание №3. Циклический оператор for.\n\n");
        System.out.println("Нарисуй с помощью for треугольник.");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*"); // Внешний цикл for отвечает за количество строк,
                // а внутренний цикл — за количество символов * в каждой строке.
            }

            System.out.println();
        }

    }
}
