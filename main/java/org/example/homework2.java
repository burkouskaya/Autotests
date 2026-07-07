package org.example;

public class homework2 {
    public static void main(String[] args) {
        System.out.println("\nЗадание №1 Операторы сравнения и логические\n");
        System.out.println("Объяви переменные: int age = 25;\n" +
                "boolean hasTicket = true;\n" +
                "boolean canEnter = age >= 18 && hasTicket;\n" +
                "System.out.println(\"Can enter: \" + canEnter);\n" +
                "Что произойдёт, если hasTicket = false?\n" +
                "Попробуй изменить && на || — как меняется логика?\n:");
        int age = 25;
        boolean hasTicket = true; // Если изменить boolean hasTicket = false, то
                                 // результат будет Can enter: false.

        boolean canEnter = age >= 18 && hasTicket;//Оператор && (логическое И) возвращает true только тогда,
                                                 // когда оба условия истинны.
        //boolean canEnter = age >= 18 || hasTicket; // Оператор || (логическое ИЛИ) возвращает true,
                                                    // если хотя бы одно из условий истинно. Т.е. выполненяется хотя бы одно условие
                                                   // когда при опер-е && требуется выполнение обоих условий.
        System.out.println("Can enter: " + canEnter);

    ///////////////////////////////////////////////////////////////////////////////////////////////////////
        System.out.println("\nЗадание №2");
        System.out.println("Объяви переменную:\n" +
                "String str = \"276\";\n" +
                "Присвой это значение таким типам как: Double, Integer, Long.\n");

        String str = "276";

        Double doubleValue = Double.parseDouble(str);
        Integer integerValue = Integer.parseInt(str);
        Long longValue = Long.parseLong(str);

        System.out.println("String: " + str);
        System.out.println("Double: " + doubleValue);
        System.out.println("Integer: " + integerValue);
        System.out.println("Long: " + longValue);
    }
}
