
import java.util.Arrays;

public class Student {
    private String name;
    private int grade;

    // Constructor
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    // toString method
    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }

    public static void main(String[] args) {

        // Create Student array
        Student[] students = {
                new Student("Marta", 82),
                new Student("Jonas", 95),
                new Student("Ieva", 71),
                new Student("Tomas", 88)
        };

        // Sort by name (A to Z)
        Arrays.sort(students,
                (s1, s2) -> s1.getName().compareTo(s2.getName())
        );

        System.out.println("By name: " + Arrays.toString(students));

        // Sort by grade (highest to lowest)
        Arrays.sort(students,
                (s1, s2) -> Integer.compare(s2.getGrade(), s1.getGrade())
        );

        System.out.println("By grade: " + Arrays.toString(students));
    }
}
