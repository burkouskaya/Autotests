package org.example;

public class homework6 {

    public static class Calculator {// Вложенный статический класс Calculator, ибо выдавало ошибку

        public int add(int a, int b) {
            return a + b;
        } // Сложение двух целых чисел

        public double add(double a, double b) {
            return a + b;
        } // Сложение двух чисел с плавающей точкой

        public int subtract(int a, int b) {
            return a - b;
        } // Вычитание двух целых чисел

        public long subtract(long a, long b) {
            return a - b;
        } // Вычитание двух длинных чисел
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int sumInt = calc.add(12, 3);
        double sumDouble = calc.add(22.5, 7.6);

        int diffInt = calc.subtract(20, 8);
        long diffLong = calc.subtract(10000012000L, 9000000000L);

        System.out.println("Сложение int: " + sumInt);
        System.out.println("Сложение double: " + sumDouble);
        System.out.println("Вычитание int: " + diffInt);
        System.out.println("Вычитание long: " + diffLong);
    }
}
