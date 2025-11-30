package task1;

public class TestStudentSort {

    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].getId() > current.getId()) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(103, "Иван Иванов", 4.2),
                new Student(101, "Петр Петров", 3.8),
                new Student(105, "Мария Сидорова", 4.8),
                new Student(102, "Анна Козлова", 4.5),
                new Student(104, "Сергей Смирнов", 3.9)
        };

        System.out.println("До сортировки:");
        for (Student student : students) {
            System.out.println(student);
        }

        insertionSort(students);

        System.out.println("\nПосле сортировки вставками по ID:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}