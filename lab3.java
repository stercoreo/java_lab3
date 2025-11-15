import java.util.Arrays;
import java.util.Comparator;

class Student {
    private String firstName;
    private String lastName;
    private int age;
    private double gpa;
    private int studentId;

    public Student(String firstName, String lastName, int age, double gpa, int studentId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gpa = gpa;
        this.studentId = studentId;
    }

    public int getAge() { return age; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return String.format("Student{name='%s %s', age=%d, gpa=%.2f, id=%d}",
                firstName, lastName, age, gpa, studentId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        if (age != student.age) return false;
        if (Double.compare(student.gpa, gpa) != 0) return false;
        if (studentId != student.studentId) return false;
        if (!firstName.equals(student.firstName)) return false;
        return lastName.equals(student.lastName);
    }
}

public class lab3 {
    public static void main(String[] args) {
        
        
        // 1. Create array
        Student[] students = {
            new Student("Ivan", "Petrenko", 20, 85.5, 101),
            new Student("Maria", "Koval", 19, 92.0, 102),
            new Student("Oleg", "Sydorenko", 20, 74.3, 103),
            new Student("Anna", "Boyko", 19, 95.5, 104),
            new Student("Dmytro", "Tkach", 21, 60.0, 105)
        };

        System.out.println("--- Initial Array ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // 2. Sorting: Age (Ascending) -> GPA (Descending)
        Arrays.sort(students, Comparator
                .comparing(Student::getAge)
                .thenComparing(Comparator.comparing(Student::getGpa).reversed())
        );

        System.out.println("\n--- Sorted Array (Age: Asc, GPA: Desc) ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // 3. Searching
        Student targetStudent = new Student("Oleg", "Sydorenko", 20, 74.3, 103);
        boolean found = false;

        System.out.println("\n--- Searching for object: " + targetStudent + " ---");

        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(targetStudent)) {
                System.out.println("Object found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Object not found.");
        }
    }
}