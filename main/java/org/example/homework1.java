package org.example;

public class homework1 {
    public static void main(String[] args) {
        System.out.println("\nЗадание №1");
        System.out.println("Объявить переменные всех 8 примитивных типов и присвоить им любые значения:");
        byte bb = 10; // самое маленькое целое — один байт
        short ss = 1000; // короткое целое, два байта
        int ii = 50000; // целое число, 4 байта
        long ll = 1000000L; // длинное целое, 8 байт
        float ff = 3.14f; // дробное, 4 байта
        double dd = 3.1415926535; // дробное, двойной длины, 8 байт
        char cc = 'A'; // символы, 2 байта, все больше 0
        boolean flag = true; // логический тип (только true & false)

        System.out.println("byte: " + bb);
        System.out.println("short: " + ss);
        System.out.println("int: " + ii);
        System.out.println("long: " + ll);
        System.out.println("float: " + ff);
        System.out.println("double: " + dd);
        System.out.println("char: " + cc);
        System.out.println("boolean: " + flag);

////////////////////////////////////////////////////////////////////////////////////////////
        System.out.println("\nЗадание №2");
        System.out.println("Приведение типов данных в Java:");

        byte b = 10;
        int i;
        double d;

        i = b; // byte -> int
        d = i; // int -> double. Приведение автоматическое, т.к. преобр-ся из типа меньшего диапазона в тип большего

        System.out.println("byte b = " + b);
        System.out.println("int i = " + i);
        System.out.println("double d = " + d);

////////////////////////////////////////////////////////////////////////////////////////////
        System.out.println("\nЗадание №3");
        System.out.println("Объявить переменные и вывести обе переменные с пояснениями, что произошло:");

        double doubleValue = 9.78;
        int intValue = (int) doubleValue; // явное приведение типов (casting): (int) doubleValue

        System.out.println("doubleValue = " + doubleValue);
        System.out.println("intValue = " + intValue);


        System.out.println("\nПояснение:");
        System.out.println("Используется явное приведение типов (casting).");
        System.out.println("При преобразовании из double в int Java не округляет число, а просто отбрасывает дробную часть.");
        System.out.println("Поэтому значение 9.78 стало 9.");
    }
}