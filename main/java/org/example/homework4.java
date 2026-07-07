package org.example;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class homework4 {
    public static void main(String[] args) {
        System.out.println("\nЗадание №1. Условные операторы if - else.\n");
        System.out.println("Напиши программу, которая проверяет возраст пользователя:\n" +
                "Если возраст < 18 → вывести \"Доступ запрещен\".\n" +
                "Если от 18 до 60 → вывести \"Доступ разрешен\".\n" +
                "Если больше 60 → вывести \"Вы в зоне риска\".");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите возраст: ");
        int age = scanner.nextInt();

        if (age < 18) {
            System.out.println("Доступ запрещен");
        } else if (age <= 60) {
            System.out.println("Доступ разрешен");
        } else {
            System.out.println("Вы в зоне риска");
        }

        scanner.close();

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        System.out.println("\nЗадание №2. Циклический оператор While\n");
        System.out.println("Объяви List и заполни его числами от 1 до 10.\n" +
                "Выведи на экран числа от 1 до 10 с помощью while.\n" +
                "Выведи числа от 10 до 1 с помощью while.\n" +
                "С помощью while найди сумму чисел всех значений твоего листа.");

// Создаем список и заполняем числами от 1 до 10
        List<Integer> numbers = new ArrayList<>();

        int i = 1;
        while (i <= 10) {
            numbers.add(i);
            i++;
        }

        // Вывод чисел от 1 до 10 с пом. while
        System.out.println("Числа от 1 до 10:");
        i = 0;
        while (i < numbers.size()) {
            System.out.print(numbers.get(i) + " ");
            i++;
        }

        // Вывод чисел от 10 до 1 с пом. while
        System.out.println("\nЧисла от 10 до 1:");
        i = numbers.size() - 1;
        while (i >= 0) {
            System.out.print(numbers.get(i) + " ");
            i--;
        }

        // Нахождение суммы элементов списка с пом. while
        int sum = 0;
        i = 0;
        while (i < numbers.size()) {
            sum += numbers.get(i);
            i++;
        }

        System.out.println("\nСумма элементов: " + sum);
    }
}
