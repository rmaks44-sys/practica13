package task4;

public class ComparableStudent implements Comparable<ComparableStudent> {
    private int id;
    private String name;
    private double gpa;
    private String faculty;

    public ComparableStudent(int id, String name, double gpa, String faculty) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.faculty = faculty;
    }

    // Собственная реализация compareTo с учетом нескольких полей
    @Override
    public int compareTo(ComparableStudent other) {
        // Сначала сравниваем по факультету
        int facultyCompare = this.faculty.compareTo(other.faculty);
        if (facultyCompare != 0) {
            return facultyCompare;
        }

        // Если факультет одинаковый, сравниваем по GPA (по убыванию)
        int gpaCompare = Double.compare(other.gpa, this.gpa);
        if (gpaCompare != 0) {
            return gpaCompare;
        }

        // Если GPA одинаковый, сравниваем по имени
        return this.name.compareTo(other.name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public String getFaculty() {
        return faculty;
    }

    @Override
    public String toString() {
        return "ComparableStudent{id=" + id + ", name='" + name +
                "', gpa=" + gpa + ", faculty='" + faculty + "'}";
    }
}