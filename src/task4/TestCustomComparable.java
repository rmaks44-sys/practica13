package task4;

import java.util.Arrays;

public class TestCustomComparable {

    public static void main(String[] args) {
        ComparableStudent[] students = {
                new ComparableStudent(101, "Иван Иванов", 4.2, "Информатика"),
                new ComparableStudent(102, "Петр Петров", 3.8, "Математика"),
                new ComparableStudent(103, "Мария Сидорова", 4.8, "Информатика"),
                new ComparableStudent(104, "Анна Козлова", 4.5, "Математика"),
                new ComparableStudent(105, "Сергей Смирнов", 3.9, "Физика"),
                new ComparableStudent(106, "Ольга Новикова", 4.1, "Информатика")
        };

        System.out.println("До сортировки:");
        for (ComparableStudent student : students) {
            System.out.println(student);
        }

        // Используем стандартную сортировку, которая использует наш compareTo
        Arrays.sort(students);

        System.out.println("\nПосле сортировки (по факультету, затем по GPA по убыванию, затем по имени):");
        for (ComparableStudent student : students) {
            System.out.println(student);
        }
    }
}