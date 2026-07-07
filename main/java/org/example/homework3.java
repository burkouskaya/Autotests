package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}

public class homework3 {
    public static void main(String[] args) {
    System.out.println("\nЗадание №1");
        System.out.println("Создайте список List<String>, наполните его 7-8 названиями любимых фильмов. Выведите список в консоль:");

        List<String> movies = new ArrayList<>();

        movies.add("Игра престолов");
        movies.add("Зелёная миля");
        movies.add("1+1");
        movies.add("Иван Васильевич меняет профессию");
        movies.add("Форрест Гамп");
        movies.add("Винченцо (коррейская версия)");
        movies.add("Розовый грех");
        movies.add("5-й элемент");

        System.out.println("Список любимых фильмов и сериалов:");
        System.out.println(movies);

//////////////////////////////////////////////////////////////////////////////////////////////////////////////

        System.out.println("\nЗадание №2");
        System.out.println("Добавьте в Set<Student> 5 студентов (одного добавьте дважды). Выведите Set на экран и поясните что произошло.");

        Set<Student> students = new HashSet<>();

        students.add(new Student("Максим"));
        students.add(new Student("Юлия"));
        students.add(new Student("София"));
        students.add(new Student("Мария"));
        students.add(new Student("Степан"));

        // Повторное добавление студента
        students.add(new Student("Степан"));// При повторном добавлении студента, он не был добавлен в Set,
                                                 // т.к. коллекция хранит только уникальные элементы.

        System.out.println(students);

///////////////////////////////////////////////////////////////////////////////////////////////////////////////
        System.out.println("\nЗадание №3");
        System.out.println("Создайте Map<String, Integer>, где ключом будет название фрукта, а значением — его цена в магазине. Заполните словарь 5-6 элементами.");

        Map<String, Integer> fruits = new HashMap<>();

        fruits.put("Груша", 10);
        fruits.put("Банан", 25);
        fruits.put("Апельсин", 15);
        fruits.put("Слива", 27);
        fruits.put("Киви", 31);
        fruits.put("Авокадо", 39);

        System.out.println(fruits);
/////////////////////////////////////////////////////////////////////////////////////////////////////////////

        System.out.println("\nЗадание №4");
        System.out.println("Создайте массив из 10 случайных целых чисел. Посчитайте и выведите сумму всех элементов массива.*");

        Random random = new Random();
        int[] numbers = new int[10];

        int sum = 0;

        // Заполнение массива случайными числами и подсчет суммы
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100); // числа от 0 до 99
            sum += numbers[i];
        }

        System.out.print("Массив: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println("\nСумма элементов: " + sum);
    }
}
