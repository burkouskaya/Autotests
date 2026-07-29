package org.example;

public class homework7 {

    static class Book {
        String title;
        String author;
        int year;

        public Book() {
            title = "Неизвестно";
            author = "Неизвестно";
            year = 0;
        } // Конструктор без параметров

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.year = 0;
        } // Конструктор с title и author

        public Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        } // Конструктор со всеми параметрами

        public void printInfo() {
            System.out.println("Название: " + title);
            System.out.println("Автор: " + author);
            System.out.println("Год: " + year);
            System.out.println();
        }
    }
///////////////////////////////////////////////////////////////////////////////////////////////////////

    static class Animal {
        public void makeSound() {
            System.out.println("Животное издает звук");
        }
    }

    static class Dog extends Animal {
    } // Класс-наследник Dog

    static class Cat extends Animal {
    } // Класс-наследник Cat

    public static void main(String[] args) {

        // Использование конструкторов
        Book book1 = new Book();
        Book book2 = new Book("Гарри Поттер и философский камень", "Джоан Роулинг");
        Book book3 = new Book("Преступление и наказание", "Фёдор Достоевский", 1866);

        System.out.println("=== Книги ===");
        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        // Использование наследования
        System.out.println("=== Животные ===");

        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.print("Собака: ");
        dog.makeSound();

        System.out.print("Кошка: ");
        cat.makeSound();
    }
}
