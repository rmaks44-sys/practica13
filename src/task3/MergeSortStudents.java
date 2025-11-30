package task3;

import java.util.ArrayList;
import java.util.List;

public class MergeSortStudents {

    public static List<Student> mergeSort(List<Student> list) {
        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;
        List<Student> left = mergeSort(new ArrayList<>(list.subList(0, mid)));
        List<Student> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())));

        return merge(left, right);
    }

    private static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                merged.add(left.get(i));
                i++;
            } else {
                merged.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            merged.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            merged.add(right.get(j));
            j++;
        }

        return merged;
    }

    public static void main(String[] args) {
        List<Student> list1 = new ArrayList<>();
        list1.add(new Student(101, "Иван Иванов", 4.2));
        list1.add(new Student(104, "Петр Петров", 3.8));
        list1.add(new Student(107, "Мария Сидорова", 4.8));

        List<Student> list2 = new ArrayList<>();
        list2.add(new Student(102, "Анна Козлова", 4.5));
        list2.add(new Student(103, "Сергей Смирнов", 3.9));
        list2.add(new Student(105, "Ольга Новикова", 4.1));
        list2.add(new Student(106, "Дмитрий Волков", 4.3));

        System.out.println("Первый список:");
        for (Student student : list1) {
            System.out.println(student);
        }

        System.out.println("\nВторой список:");
        for (Student student : list2) {
            System.out.println(student);
        }

        // Объединяем списки
        List<Student> mergedList = new ArrayList<>(list1);
        mergedList.addAll(list2);

        // Сортируем слиянием
        List<Student> sortedList = mergeSort(mergedList);

        System.out.println("\nОбъединенный отсортированный список:");
        for (Student student : sortedList) {
            System.out.println(student);
        }
    }
}